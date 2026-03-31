package com.rg3cp.service;

import com.rg3cp.domain.entity.Decision;
import com.rg3cp.domain.entity.Observation;
import com.rg3cp.domain.entity.Project;
import com.rg3cp.domain.entity.Zone;
import com.rg3cp.dto.DecisionDto;
import com.rg3cp.exception.NotFoundException;
import com.rg3cp.mapper.DecisionMapper;
import com.rg3cp.repository.DecisionRepository;
import com.rg3cp.repository.ObservationRepository;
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
public class DecisionService {

    private final DecisionRepository decisionRepository;
    private final ProjectRepository projectRepository;
    private final ZoneRepository zoneRepository;
    private final ObservationRepository observationRepository;
    private final CodeGenerator codeGenerator;
    private final DecisionMapper decisionMapper;

    public DecisionDto create(DecisionDto dto) {
        Decision decision = new Decision();
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new NotFoundException("Project not found"));
        Zone zone = zoneRepository.findById(dto.getZoneId())
                .orElseThrow(() -> new NotFoundException("Zone not found"));
        Observation observation = observationRepository.findById(dto.getObservationId())
                .orElseThrow(() -> new NotFoundException("Observation not found"));
        decision.setProject(project);
        decision.setZone(zone);
        decision.setObservation(observation);
        decision.setTitle(dto.getTitle());
        decision.setDescription(dto.getDescription());
        decision.setCode(codeGenerator.generate(EntityCodeType.DECISION));
        Decision saved = decisionRepository.save(decision);
        return decisionMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public DecisionDto get(UUID id) {
        Decision decision = decisionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Decision not found"));
        return decisionMapper.toDto(decision);
    }

    @Transactional(readOnly = true)
    public List<DecisionDto> list(UUID projectId, UUID zoneId, UUID observationId) {
        List<Decision> decisions;
        if (observationId != null) {
            decisions = decisionRepository.findByObservationId(observationId);
        } else if (zoneId != null) {
            decisions = decisionRepository.findByZoneId(zoneId);
        } else if (projectId != null) {
            decisions = decisionRepository.findByProjectId(projectId);
        } else {
            decisions = decisionRepository.findAll();
        }
        return decisions.stream().map(decisionMapper::toDto).collect(Collectors.toList());
    }

    public DecisionDto update(UUID id, DecisionDto dto) {
        Decision decision = decisionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Decision not found"));
        if (dto.getProjectId() != null && !dto.getProjectId().equals(decision.getProject().getId())) {
            Project project = projectRepository.findById(dto.getProjectId())
                    .orElseThrow(() -> new NotFoundException("Project not found"));
            decision.setProject(project);
        }
        if (dto.getZoneId() != null && !dto.getZoneId().equals(decision.getZone().getId())) {
            Zone zone = zoneRepository.findById(dto.getZoneId())
                    .orElseThrow(() -> new NotFoundException("Zone not found"));
            decision.setZone(zone);
        }
        if (dto.getObservationId() != null && !dto.getObservationId().equals(decision.getObservation().getId())) {
            Observation observation = observationRepository.findById(dto.getObservationId())
                    .orElseThrow(() -> new NotFoundException("Observation not found"));
            decision.setObservation(observation);
        }
        decision.setTitle(dto.getTitle());
        decision.setDescription(dto.getDescription());
        return decisionMapper.toDto(decision);
    }

    public void delete(UUID id) {
        if (!decisionRepository.existsById(id)) {
            throw new NotFoundException("Decision not found");
        }
        decisionRepository.deleteById(id);
    }
}

