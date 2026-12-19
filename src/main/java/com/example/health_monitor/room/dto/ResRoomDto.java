package com.example.health_monitor.room.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@ToString
public class ResRoomDto {
    private Long idx;
    private String title;
    private String code;
    @JsonProperty(value = "created_at")
    private LocalDateTime createdAt;
}