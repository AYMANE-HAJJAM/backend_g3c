package com.rg3cp.mapper;

import com.rg3cp.domain.entity.Project;
import com.rg3cp.dto.ProjectDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectDto toDto(Project entity);

    Project toEntity(ProjectDto dto);
}

