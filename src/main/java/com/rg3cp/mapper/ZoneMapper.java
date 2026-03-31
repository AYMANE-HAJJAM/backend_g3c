package com.rg3cp.mapper;

import com.rg3cp.domain.entity.Zone;
import com.rg3cp.dto.ZoneDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ZoneMapper {

    @Mapping(source = "project.id", target = "projectId")
    @Mapping(source = "parentZone.id", target = "parentZoneId")
    ZoneDto toDto(Zone entity);
}

