package com.example.health_monitor.listener.event;

import com.example.health_monitor.alert.domain.Category;
import com.example.health_monitor.bio_data.BioDataEntity;
import com.example.health_monitor.bio_data.domain.Status;
import com.example.health_monitor.user.UserEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Builder
@Getter
public class EmergencyBioDataEvent {
    private final Category category;
    private final BioDataEntity bioData;
    private final UserEntity user;
}
