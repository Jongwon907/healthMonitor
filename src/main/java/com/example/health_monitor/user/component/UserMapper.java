package com.example.health_monitor.user.component;

import com.example.health_monitor.user.UserEntity;
import com.example.health_monitor.user.dto.ReqUserDto;
import com.example.health_monitor.user.dto.ResUserDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    ResUserDto entityToResDto(UserEntity user);
}
