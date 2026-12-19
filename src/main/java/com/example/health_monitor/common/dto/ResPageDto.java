package com.example.health_monitor.common.dto;

import lombok.Builder;
import lombok.Getter;
import org.springframework.data.domain.Page;

import java.util.List;

@Getter
public class ResPageDto<T> {
    private final List<T> data;
    private final Integer total;
    private final Integer number;

    @Builder
    public ResPageDto(Page<T> page) {
        this.data = page.getContent();
        this.total = page.getTotalPages();
        this.number = page.getNumber();
    }
}
