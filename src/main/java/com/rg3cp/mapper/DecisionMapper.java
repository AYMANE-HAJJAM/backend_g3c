package com.rg3cp.mapper;

import com.rg3cp.domain.entity.Decision;
import com.rg3cp.dto.DecisionDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DecisionMapper {

    @Mapping(source = "project.id", target = "projectId")
    @Mapping(source = "zone.id", target = "zoneId")
    @Mapping(source = "observation.id", target = "observationId")
    DecisionDto toDto(Decision entity);
}

