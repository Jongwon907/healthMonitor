package com.example.health_monitor.bio_data.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@Builder
public class ResBioDataDto {
    private final Long idx;
    private final Integer heartRate;
    private final Integer activity;
    private final Integer oxygenSaturation;
    private final Integer totalSleep;
    private final LocalDateTime createdAt;
}