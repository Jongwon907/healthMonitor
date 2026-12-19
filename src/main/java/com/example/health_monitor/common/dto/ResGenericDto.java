package com.example.health_monitor.common.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@ToString
public class ResGenericDto<T> {
    private final T data;
    private final Header header;

    @Builder
    @Getter
    @ToString
    public static class Header { private final String msg; }

    public static <T> ResGenericDto<T> of(T data, String msg) {
        return ResGenericDto.<T>builder()
                .data(data)
                .header(Header.builder().msg(msg).build())
                .build();
    }
}
