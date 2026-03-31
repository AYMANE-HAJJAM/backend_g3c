package com.rg3cp.mapper;

import com.rg3cp.domain.entity.Media;
import com.rg3cp.dto.MediaDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MediaMapper {

    @Mapping(source = "project.id", target = "projectId")
    @Mapping(source = "zone.id", target = "zoneId")
    MediaDto toDto(Media entity);
}

