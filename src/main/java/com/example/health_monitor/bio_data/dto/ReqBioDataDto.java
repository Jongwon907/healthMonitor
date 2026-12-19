package com.example.health_monitor.bio_data.dto;

import com.example.health_monitor.bio_data.domain.Status;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ReqBioDataDto {
    @JsonProperty(value = "user_id")
    private final Long userId;
    @NotNull(message = "심박수는 필수입니다.")
//    @Min(value = 30, message = "심박수는 30 이상이어야 합니다.")
//    @Max(value = 220, message = "심박수는 220 이하여야 합니다.")
    @JsonProperty(value = "heart_rate")
    private final Integer heartRate;
    @NotNull(message = "활동량은 필수입니다.")
//    @Min(value = 0, message = "활동량은 0 이상이어야 합니다.")
    private final Integer activity;
    @NotNull(message = "산소포화도는 필수입니다.")
//    @Min(value = 70, message = "산소포화도는 70 이상이어야 합니다.")
//    @Max(value = 100, message = "산소포화도는 100 이하여야 합니다.")
    @JsonProperty(value = "oxygen_saturation")
    private final Integer oxygenSaturation;
    @JsonProperty(value = "total_sleep")
    private final Integer totalSleep;
    private final Status status;
}
