package com.example.health_monitor.alert.dto;

import com.example.health_monitor.bio_data.domain.Status;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Builder
@ToString
@Getter
@Setter
public class ResAlertDto {
    private Long idx;
    private String content;
    @JsonProperty(value = "created_at")
    private LocalDateTime createdAt;
}
