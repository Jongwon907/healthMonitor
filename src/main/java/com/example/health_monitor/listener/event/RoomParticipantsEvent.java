package com.example.health_monitor.listener.event;

import com.example.health_monitor.alert.domain.Category;
import com.example.health_monitor.bio_data.BioDataEntity;
import com.example.health_monitor.bio_data.domain.Status;
import com.example.health_monitor.room.RoomEntity;
import com.example.health_monitor.user.UserEntity;
import com.example.health_monitor.user_room.UserRoomEntity;
import lombok.*;

@RequiredArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class RoomParticipantsEvent {
    private final Category category;
    private final Status status;
    private final RoomEntity room;
    private final UserEntity user;
    private final String token;
}
