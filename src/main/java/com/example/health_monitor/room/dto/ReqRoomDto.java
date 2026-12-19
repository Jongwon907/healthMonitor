package com.example.health_monitor.room.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@ToString
@Getter
@RequiredArgsConstructor
public class ReqRoomDto {
    @NotBlank
    private final String title;
    private final Long userId;
}
