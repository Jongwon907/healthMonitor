package com.example.health_monitor.user_room.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@ToString
@RequiredArgsConstructor
public class ResUserBioDataDto {
    private final String nickname;
    @JsonProperty("oxygen_saturation")
    private final Integer oxygenSaturation;
    @JsonProperty("heart_rate")
    private final Integer heartRate;
    private final String content;
}
