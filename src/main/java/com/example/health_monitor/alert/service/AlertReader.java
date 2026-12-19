package com.example.health_monitor.alert.service;

import com.example.health_monitor.alert.component.AlertMapper;
import com.example.health_monitor.alert.AlertRepository;
import com.example.health_monitor.alert.dto.ResAlertDto;
import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AlertReader {
    private final AlertRepository alertRepository;
    private final AlertMapper alertMapper;

    public ResAlertDto findById(Long alertId) {
        var entity = alertRepository.findById(alertId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        return alertMapper.entityToResDto(entity);
    }

    public Page<ResAlertDto> findByUserId(Long userId, Pageable pageable) {
        return alertRepository.findByUser_Idx(userId, pageable);
    }
}
