package com.example.health_monitor.user.domain;

import lombok.Getter;

@Getter
public enum Role {
    ADMIN, USER;

    public static Role from(String name) { return Role.valueOf(name); }
}
