package com.example.health_monitor.alert_user.service;

import com.example.health_monitor.alert.AlertRepository;
import com.example.health_monitor.alert.component.AlertMapper;
import com.example.health_monitor.alert.dto.ResAlertDto;
import com.example.health_monitor.alert_user.AlertUserEntity;
import com.example.health_monitor.alert_user.AlertUserRepository;
import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import com.example.health_monitor.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AlertUserService {
    private final AlertRepository alertRepository;
    private final UserRepository userRepository;
    private final AlertUserRepository alertUserRepository;
    private final AlertMapper alertMapper;

    @Transactional
    public ResAlertDto getUserAlert(Long alertId, Long userId) {
        var alertUser = alertUserRepository.findByAlert_IdxAndUser_Idx(alertId, userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        if(alertUser.getIsRead().equals(Boolean.FALSE)) alertUser.setIsRead(true);
        return alertMapper.entityToResDto(alertUser.getAlert());
    }

    @Transactional
    public Long linkAlertToUser(Long alertId, Long userId) {
        var alert = alertRepository.findById(alertId)
                        .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));
        var user = userRepository.findById(userId)
                        .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        var alertUser = alertUserRepository.save(
                AlertUserEntity.builder()
                        .alert(alert)
                        .user(user)
                        .build());
        return alertUser.getIdx();
    }
}
