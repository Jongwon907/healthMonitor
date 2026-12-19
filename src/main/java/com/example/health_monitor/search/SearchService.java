package com.example.health_monitor.search;

import com.example.health_monitor.common.dto.ResPageDto;
import com.example.health_monitor.room.RoomRepository;
import com.example.health_monitor.room.dto.ResRoomDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SearchService {
    private final RoomRepository roomRepository;

}
