package com.rg3cp.service;

import com.rg3cp.domain.entity.Project;
import com.rg3cp.dto.ProjectDto;
import com.rg3cp.exception.NotFoundException;
import com.rg3cp.mapper.ProjectMapper;
import com.rg3cp.repository.ProjectRepository;
import com.rg3cp.util.CodeGenerator;
import com.rg3cp.util.EntityCodeType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;
    private final CodeGenerator codeGenerator;

    public ProjectDto create(ProjectDto dto) {
        Project project = projectMapper.toEntity(dto);
        project.setCode(codeGenerator.generate(EntityCodeType.PROJECT));
        Project saved = projectRepository.save(project);
        return projectMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public ProjectDto get(UUID id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Project not found"));
        return projectMapper.toDto(project);
    }

    @Transactional(readOnly = true)
    public List<ProjectDto> list() {
        return projectRepository.findAll().stream()
                .map(projectMapper::toDto)
                .collect(Collectors.toList());
    }

    public ProjectDto update(UUID id, ProjectDto dto) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Project not found"));
        project.setName(dto.getName());
        project.setDescription(dto.getDescription());
        return projectMapper.toDto(project);
    }

    public void delete(UUID id) {
        if (!projectRepository.existsById(id)) {
            throw new NotFoundException("Project not found");
        }
        projectRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Project getEntity(UUID id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Project not found"));
    }
}

