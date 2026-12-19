package com.example.health_monitor.listener;

import com.example.health_monitor.alert.AlertEntity;
import com.example.health_monitor.alert.AlertRepository;
import com.example.health_monitor.alert.domain.Category;
import com.example.health_monitor.alert.service.FcmService;
import com.example.health_monitor.alert_user.AlertUserEntity;
import com.example.health_monitor.alert_user.AlertUserRepository;
import com.example.health_monitor.bio_data.BioDataEntity;
import com.example.health_monitor.bio_data.domain.Status;
import com.example.health_monitor.listener.event.EmergencyBioDataEvent;
import com.example.health_monitor.listener.event.RoomParticipantsEvent;
import com.example.health_monitor.user.UserEntity;
import com.example.health_monitor.user_room.UserRoomEntity;
import com.google.firebase.messaging.FirebaseMessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class AlertGenerator {
    private final AlertRepository alertRepository;
    private final AlertUserRepository alertUserRepository;
    private final FcmService fcmService;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public Long generateEmergencyBioDataAlert(EmergencyBioDataEvent event) throws FirebaseMessagingException {
        var alertEntity = AlertEntity.builder()
                .bioData(event.getBioData())
                .content(event.getCategory().getContent())
                .build();
        var alert = alertRepository.save(alertEntity);

        fcmService.sendNotification(event.getUser().getToken(), Category.BIO_DATA.getContent(),"건강 이상 감지");

       var alterUserEntity = alertUserRepository.save(
                AlertUserEntity.builder()
                        .alert(alert)
                        .user(event.getUser())
                        .build());
       return alterUserEntity.getIdx();
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public Long generateRoomParticipantsAlert(RoomParticipantsEvent event) throws FirebaseMessagingException {
        var alertEntity = AlertEntity.builder()
                .content(event.getCategory().getContent())
                .build();
        var alert = alertRepository.save(alertEntity);
        var room = event.getRoom();

        var tokens = room.getUserRooms()
                .stream()
                .map(ur -> ur.getUser().getToken())
                .toList();

        for(var token: tokens) fcmService.sendNotification(token,
                Category.PARTICIPANTS_ROOM.getContent(),
                event.getUser().getNickname() + "님께서 방에 참가하셨습니다.");

        var alterUserEntity = alertUserRepository.save(
                AlertUserEntity.builder()
                        .alert(alert)
                        .user(event.getUser())
                        .build());
        return alterUserEntity.getIdx();
    }
}
