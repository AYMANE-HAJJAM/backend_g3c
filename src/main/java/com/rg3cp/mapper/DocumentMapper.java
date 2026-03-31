package com.rg3cp.mapper;

import com.rg3cp.domain.entity.Document;
import com.rg3cp.dto.DocumentDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DocumentMapper {

    @Mapping(source = "project.id", target = "projectId")
    @Mapping(source = "zone.id", target = "zoneId")
    DocumentDto toDto(Document entity);
}

