package com.example.health_monitor.application;

import com.example.health_monitor.common.dto.ResGenericDto;
import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import com.example.health_monitor.user.UserRepository;
import com.example.health_monitor.user.component.UserMapper;
import com.example.health_monitor.user.dto.ResUserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class LoginController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserMapper userMapper;

    @PostMapping("/login")
    public ResponseEntity<ResGenericDto<ResUserDto>> login(@RequestBody Map<String, String> loginData) {
        String inputId = loginData.get("userId");
        String inputPw = loginData.get("password");

        var user = userRepository.findByUsername(inputId)
                        .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        if(!bCryptPasswordEncoder.matches(inputPw, user.getPassword()))
            throw new BusinessException(ErrorCode.FORBIDDEN);
        return ResponseEntity.ok(ResGenericDto.of(userMapper.entityToResDto(user), "로그인 성공!"));
    }
}