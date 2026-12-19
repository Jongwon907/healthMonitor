package com.example.health_monitor.user.dto;

import com.example.health_monitor.user.domain.Gender;
import com.example.health_monitor.user.domain.Role;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Builder
@ToString
@Getter
public class ResUserDto {
    private Long idx;
    private String username;
    private String nickname;
    @JsonProperty(value = "phone_number")
    private String phoneNumber;
    private Gender gender;
    private Role role;
    @JsonProperty(value = "created_at")
    private LocalDateTime createdAt;
    @JsonProperty(value = "updated_at")
    private LocalDateTime updatedAt;
}
