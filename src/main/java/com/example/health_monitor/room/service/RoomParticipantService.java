package com.example.health_monitor.room.service;

import com.example.health_monitor.alert.domain.Category;
import com.example.health_monitor.common.dto.ResPageDto;
import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import com.example.health_monitor.listener.event.RoomParticipantsEvent;
import com.example.health_monitor.room.RoomEntity;
import com.example.health_monitor.room.RoomRepository;
import com.example.health_monitor.room.component.RoomMapper;
import com.example.health_monitor.room.dto.ResRoomDto;
import com.example.health_monitor.user.UserRepository;
import com.example.health_monitor.user.component.UserMapper;
import com.example.health_monitor.user.dto.ResUserDto;
import com.example.health_monitor.user_room.UserRoomEntity;
import com.example.health_monitor.user_room.UserRoomRepository;
import com.example.health_monitor.user_room.dto.ResUserBioDataDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomParticipantService {
    private final UserRoomRepository userRoomRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final RoomMapper roomMapper;
    private final ApplicationEventPublisher applicationEventPublisher;

    @Transactional
    public Long participantsUser(Long roomId, Long userId) {
        var user = userRepository.findById(userId)
                        .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        var room = roomRepository.findById(roomId)
                        .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        applicationEventPublisher.publishEvent(RoomParticipantsEvent.builder()
                                .user(user)
                                .room(room)
                                .category(Category.PARTICIPANTS_ROOM)
                                .build());

        var entity = userRoomRepository.save(
                UserRoomEntity.builder()
                        .room(room)
                        .user(user)
                        .build());

        return entity.getIdx();
    }
    @Transactional
    public ResRoomDto participantsUser(String code, Long userId) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        var room = roomRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        applicationEventPublisher.publishEvent(RoomParticipantsEvent.builder()
                .user(user)
                .room(room)
                .category(Category.PARTICIPANTS_ROOM)
                .build());

        userRoomRepository.save(
                UserRoomEntity.builder()
                        .room(room)
                        .user(user)
                        .build());

        return roomMapper.entityToResDto(room);
    }

    @Transactional(readOnly = true)
    public ResRoomDto findRoomByUser_Idx(Long userId) {
        var list = userRoomRepository.findByUser_Idx(userId);
        if(list.isEmpty()) return null;
        var entity = list.get(0);
        return roomMapper.entityToResDto(entity.getRoom());
    }
    @Transactional(readOnly = true)
    public ResPageDto<ResUserBioDataDto> getMembersByRoomId(Long roomId, Pageable pageable) {
        var page = roomRepository.findUserBioDataById(roomId, pageable);
        log.info("page: {}",page);
        return ResPageDto.<ResUserBioDataDto>builder()
                .page(page)
                .build();
    }

    @Transactional
    public Long delete(Long roomId, Long userId) {
        var userRoom = userRoomRepository.findByUser_IdxAndRoom_Idx(userId, roomId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        var room = userRoom.getRoom();
        userRoomRepository.deleteById(userRoom.getIdx());

        if (!userRoomRepository.existsByRoom_Idx(room.getIdx())) { roomRepository.delete(room); }
        return userRoom.getIdx();
    }
}
