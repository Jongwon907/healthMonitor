package com.example.health_monitor.bio_data.service;

import com.example.health_monitor.alert.domain.Category;
import com.example.health_monitor.bio_data.component.BioDataAnalyzer;
import com.example.health_monitor.bio_data.component.BioDataMapper;
import com.example.health_monitor.bio_data.BioDataRepository;
import com.example.health_monitor.bio_data.domain.Status;
import com.example.health_monitor.bio_data.dto.ReqBioDataDto;
import com.example.health_monitor.bio_data.dto.ResBioDataDto;
import com.example.health_monitor.common.error.domain.ErrorCode;
import com.example.health_monitor.common.error.exception.BusinessException;
import com.example.health_monitor.listener.event.EmergencyBioDataEvent;
import com.example.health_monitor.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BioDataService {
    private final BioDataRepository bioDataRepository;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final BioDataMapper bioDataMapper;
    private final UserRepository userRepository;
    private final BioDataAnalyzer bioDataAnalyzer;

    @Transactional
    public ResBioDataDto saveBioData(ReqBioDataDto reqBioDataDto) {
        var user = userRepository.findById(reqBioDataDto.getUserId())
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        Status status = bioDataAnalyzer.analyze(reqBioDataDto);
        var entity = bioDataMapper.reqDtoToEntity(reqBioDataDto);
        entity.setUser(user);
        entity.setStatus(status);
        var bioData = bioDataRepository.save(entity);

        if(!status.equals(Status.NORMAL))
            applicationEventPublisher.publishEvent(
                    EmergencyBioDataEvent.builder()
                            .category(Category.BIO_DATA)
                            .bioData(bioData)
                            .user(user)
                            .build());

        return bioDataMapper.entityToResDto(bioData);
    }
}
