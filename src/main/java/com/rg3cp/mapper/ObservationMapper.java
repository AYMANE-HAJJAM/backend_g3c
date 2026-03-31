package com.rg3cp.mapper;

import com.rg3cp.domain.entity.Observation;
import com.rg3cp.dto.ObservationDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ObservationMapper {

    @Mapping(source = "project.id", target = "projectId")
    @Mapping(source = "zone.id", target = "zoneId")
    @Mapping(source = "element.id", target = "elementId")
    ObservationDto toDto(Observation entity);
}

