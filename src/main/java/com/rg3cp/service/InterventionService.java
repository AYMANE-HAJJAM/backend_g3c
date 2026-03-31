package com.rg3cp.service;

import com.rg3cp.domain.entity.Decision;
import com.rg3cp.domain.entity.Intervention;
import com.rg3cp.domain.entity.Project;
import com.rg3cp.domain.entity.Zone;
import com.rg3cp.dto.InterventionDto;
import com.rg3cp.exception.NotFoundException;
import com.rg3cp.mapper.InterventionMapper;
import com.rg3cp.repository.DecisionRepository;
import com.rg3cp.repository.InterventionRepository;
import com.rg3cp.repository.ProjectRepository;
import com.rg3cp.repository.ZoneRepository;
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
public class InterventionService {

    private final InterventionRepository interventionRepository;
    private final ProjectRepository projectRepository;
    private final ZoneRepository zoneRepository;
    private final DecisionRepository decisionRepository;
    private final CodeGenerator codeGenerator;
    private final InterventionMapper interventionMapper;

    public InterventionDto create(InterventionDto dto) {
        Intervention intervention = new Intervention();
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new NotFoundException("Project not found"));
        Zone zone = zoneRepository.findById(dto.getZoneId())
                .orElseThrow(() -> new NotFoundException("Zone not found"));
        Decision decision = decisionRepository.findById(dto.getDecisionId())
                .orElseThrow(() -> new NotFoundException("Decision not found"));
        intervention.setProject(project);
        intervention.setZone(zone);
        intervention.setDecision(decision);
        intervention.setTitle(dto.getTitle());
        intervention.setDescription(dto.getDescription());
        intervention.setPlannedDate(dto.getPlannedDate());
        intervention.setExecutedDate(dto.getExecutedDate());
        intervention.setCode(codeGenerator.generate(EntityCodeType.INTERVENTION));
        Intervention saved = interventionRepository.save(intervention);
        return interventionMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public InterventionDto get(UUID id) {
        Intervention intervention = interventionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Intervention not found"));
        return interventionMapper.toDto(intervention);
    }

    @Transactional(readOnly = true)
    public List<InterventionDto> list(UUID projectId, UUID zoneId, UUID decisionId) {
        List<Intervention> interventions;
        if (decisionId != null) {
            interventions = interventionRepository.findByDecisionId(decisionId);
        } else if (zoneId != null) {
            interventions = interventionRepository.findByZoneId(zoneId);
        } else if (projectId != null) {
            interventions = interventionRepository.findByProjectId(projectId);
        } else {
            interventions = interventionRepository.findAll();
        }
        return interventions.stream().map(interventionMapper::toDto).collect(Collectors.toList());
    }

    public InterventionDto update(UUID id, InterventionDto dto) {
        Intervention intervention = interventionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Intervention not found"));
        if (dto.getProjectId() != null && !dto.getProjectId().equals(intervention.getProject().getId())) {
            Project project = projectRepository.findById(dto.getProjectId())
                    .orElseThrow(() -> new NotFoundException("Project not found"));
            intervention.setProject(project);
        }
        if (dto.getZoneId() != null && !dto.getZoneId().equals(intervention.getZone().getId())) {
            Zone zone = zoneRepository.findById(dto.getZoneId())
                    .orElseThrow(() -> new NotFoundException("Zone not found"));
            intervention.setZone(zone);
        }
        if (dto.getDecisionId() != null && !dto.getDecisionId().equals(intervention.getDecision().getId())) {
            Decision decision = decisionRepository.findById(dto.getDecisionId())
                    .orElseThrow(() -> new NotFoundException("Decision not found"));
            intervention.setDecision(decision);
        }
        intervention.setTitle(dto.getTitle());
        intervention.setDescription(dto.getDescription());
        intervention.setPlannedDate(dto.getPlannedDate());
        intervention.setExecutedDate(dto.getExecutedDate());
        return interventionMapper.toDto(intervention);
    }

    public void delete(UUID id) {
        if (!interventionRepository.existsById(id)) {
            throw new NotFoundException("Intervention not found");
        }
        interventionRepository.deleteById(id);
    }
}

