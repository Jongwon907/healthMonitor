package com.example.health_monitor.user.service;

import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import com.example.health_monitor.user.UserEntity;
import com.example.health_monitor.user.UserRepository;
import com.example.health_monitor.user.component.UserMapper;
import com.example.health_monitor.user.dto.ResTokenDto;
import com.example.health_monitor.user.dto.ReqUserDto;
import com.example.health_monitor.user.dto.ResUserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Transactional
    public ResUserDto save(ReqUserDto reqUserDto) {
        var user = userRepository.save(UserEntity.builder()
                .nickname(reqUserDto.getNickname())
                .password(bCryptPasswordEncoder.encode(reqUserDto.getPassword()))
                .username(reqUserDto.getUsername())
                .phoneNumber(reqUserDto.getPhoneNumber())
                .gender(reqUserDto.getGender())
                .role(reqUserDto.getRole())
                .build());
        return userMapper.entityToResDto(user);
    }

    @Transactional(readOnly = true)
    public ResUserDto findById(Long userId) {
        var entity = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        return userMapper.entityToResDto(entity);
    }
    @Transactional(readOnly = true)
    public String getToken(Long userId) {
        var entity = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        return entity.getToken();
    }
    @Transactional(readOnly = true)
    public Boolean existsByName(String nickname) {
        return userRepository.existsByNickname(nickname);
    }
    @Transactional
    public void delete(Long userId) {
        if(!userRepository.existsById(userId))
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND);

        userRepository.deleteById(userId);
    }
}
