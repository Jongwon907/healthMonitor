package com.example.health_monitor.alert.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Category {
    BIO_DATA("바이오 데이터 알림"), PARTICIPANTS_ROOM("방 참가했습니다");
    private final String content;
}