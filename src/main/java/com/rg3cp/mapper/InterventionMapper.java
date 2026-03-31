package com.rg3cp.mapper;

import com.rg3cp.domain.entity.Intervention;
import com.rg3cp.dto.InterventionDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InterventionMapper {

    @Mapping(source = "project.id", target = "projectId")
    @Mapping(source = "zone.id", target = "zoneId")
    @Mapping(source = "decision.id", target = "decisionId")
    InterventionDto toDto(Intervention entity);
}

