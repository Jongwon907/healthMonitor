package com.example.health_monitor.alert.component;

import com.example.health_monitor.alert.AlertEntity;
import com.example.health_monitor.alert.dto.ResAlertDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AlertMapper {
    ResAlertDto entityToResDto(AlertEntity alert);
}
