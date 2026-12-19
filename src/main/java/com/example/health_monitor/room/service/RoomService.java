package com.example.health_monitor.room.service;

import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import com.example.health_monitor.room.RoomEntity;
import com.example.health_monitor.room.component.CodeGenerator;
import com.example.health_monitor.room.component.RoomMapper;
import com.example.health_monitor.room.RoomRepository;
import com.example.health_monitor.room.dto.ReqRoomDto;
import com.example.health_monitor.room.dto.ResRoomDto;
import com.example.health_monitor.user.component.UserMapper;
import com.example.health_monitor.user.dto.ReqUserDto;
import com.example.health_monitor.user.dto.ResUserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;
    private final RoomMapper roomMapper;
    private final CodeGenerator codeGenerator;

    @Transactional
    public ResRoomDto save(ReqRoomDto reqRoomDto) {
        var entity = roomMapper.reqDtoToEntity(reqRoomDto);
        entity.setCode(codeGenerator.generateCode());
        roomRepository.save(entity);

        return roomMapper.entityToResDto(entity);
    }

    @Transactional(readOnly = true)
    public ResRoomDto findById(Long roomId) {
        var entity = roomRepository.findById(roomId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        return roomMapper.entityToResDto(entity);
    }
}
