package com.example.health_monitor.bio_data.component;

import com.example.health_monitor.bio_data.BioDataEntity;
import com.example.health_monitor.bio_data.dto.ReqBioDataDto;
import com.example.health_monitor.bio_data.dto.ResBioDataDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BioDataMapper {
    BioDataEntity reqDtoToEntity(ReqBioDataDto reqBioDataDto);
    ResBioDataDto entityToResDto(BioDataEntity bioDataEntity);
}
