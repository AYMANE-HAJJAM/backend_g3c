package com.rg3cp.mapper;

import com.rg3cp.domain.entity.LabTest;
import com.rg3cp.dto.LabTestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LabTestMapper {

    @Mapping(source = "zone.id", target = "zoneId")
    @Mapping(source = "material.id", target = "materialId")
    @Mapping(source = "laboratory.id", target = "laboratoryId")
    @Mapping(source = "document.id", target = "documentId")
    LabTestDto toDto(LabTest entity);
}

