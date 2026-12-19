package com.example.health_monitor.note.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@RequiredArgsConstructor
@ToString
public class ResNoteDto {
    private final Long idx;
    private final String content;
    private final LocalDateTime createdAt;
}
