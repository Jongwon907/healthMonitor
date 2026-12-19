package com.example.health_monitor.bio_data.component;

import com.example.health_monitor.bio_data.domain.Status;
import com.example.health_monitor.bio_data.dto.ReqBioDataDto;
import org.springframework.stereotype.Component;

@Component
public class BioDataAnalyzer {
    public Status analyze(ReqBioDataDto reqBioDataDto) {
        if(reqBioDataDto.getHeartRate() > 140 || reqBioDataDto.getOxygenSaturation() < 90)
            return Status.EMERGENCY;
        return Status.NORMAL;
    }
}
