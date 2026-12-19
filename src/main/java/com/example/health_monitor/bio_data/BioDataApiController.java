package com.example.health_monitor.bio_data;

import com.example.health_monitor.bio_data.dto.ReqBioDataDto;
import com.example.health_monitor.bio_data.service.BioDataService;
import com.example.health_monitor.common.dto.ResGenericDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bio_data")
public class BioDataApiController {
    private final BioDataService bioDataService;

    @PostMapping
    public ResponseEntity<?> receiveBioData(@RequestBody @Valid ReqBioDataDto reqBioDataDto) {
        return ResponseEntity
                .ok(ResGenericDto.of(bioDataService.saveBioData(reqBioDataDto), "바이오 데이터 저장 완료"));
    }
}
