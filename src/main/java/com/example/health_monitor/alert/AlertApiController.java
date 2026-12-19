package com.example.health_monitor.alert;

import com.example.health_monitor.alert.service.AlertReader;
import com.example.health_monitor.common.dto.ResGenericDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/alerts")
public class AlertApiController {
    private final AlertReader alertReader;

    @GetMapping
    public ResponseEntity<?> getAlert(@RequestParam("user_id") Long userId,
                                      @PageableDefault(direction = Sort.Direction.DESC, sort = "CreatedAt") Pageable pageable) {
        return ResponseEntity.ok(ResGenericDto.of(alertReader.findByUserId(userId, pageable), "알림 조회 완료"));
    }
}
