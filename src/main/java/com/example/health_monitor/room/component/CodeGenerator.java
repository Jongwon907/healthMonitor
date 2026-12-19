package com.example.health_monitor.room.component;

import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
@Component
public class CodeGenerator {

    public String generateCode() {
        SecureRandom secureRandom = new SecureRandom();
        return String.format("%06d",secureRandom.nextInt(1_000_000));
    }
}
