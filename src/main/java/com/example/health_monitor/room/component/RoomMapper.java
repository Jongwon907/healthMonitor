package com.example.health_monitor.room.component;

import com.example.health_monitor.room.RoomEntity;
import com.example.health_monitor.room.dto.ReqRoomDto;
import com.example.health_monitor.room.dto.ResRoomDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoomMapper {
    RoomEntity reqDtoToEntity(ReqRoomDto reqRoomDto);
    ResRoomDto entityToResDto(RoomEntity room);
}
