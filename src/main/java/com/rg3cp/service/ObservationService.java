package com.rg3cp.service;

import com.rg3cp.domain.entity.Element;
import com.rg3cp.domain.entity.Observation;
import com.rg3cp.domain.entity.Project;
import com.rg3cp.domain.entity.Zone;
import com.rg3cp.dto.ObservationDto;
import com.rg3cp.exception.NotFoundException;
import com.rg3cp.mapper.ObservationMapper;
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
public class ObservationService {

    private final ObservationRepository observationRepository;
    private final ProjectRepository projectRepository;
    private final ZoneRepository zoneRepository;
    private final CodeGenerator codeGenerator;
    private final ObservationMapper observationMapper;

    public ObservationDto create(ObservationDto dto) {
        Observation observation = new Observation();
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new NotFoundException("Project not found"));
        Zone zone = zoneRepository.findById(dto.getZoneId())
                .orElseThrow(() -> new NotFoundException("Zone not found"));
        observation.setProject(project);
        observation.setZone(zone);
        observation.setTitle(dto.getTitle());
        observation.setDescription(dto.getDescription());
        observation.setSeverity(dto.getSeverity());
        observation.setObservedAt(dto.getObservedAt());
        observation.setAuthor(dto.getAuthor());
        observation.setCode(codeGenerator.generate(EntityCodeType.OBSERVATION));
        Observation saved = observationRepository.save(observation);
        return observationMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public ObservationDto get(UUID id) {
        Observation observation = observationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Observation not found"));
        return observationMapper.toDto(observation);
    }

    @Transactional(readOnly = true)
    public List<ObservationDto> list(UUID projectId, UUID zoneId) {
        List<Observation> observations;
        if (zoneId != null) {
            observations = observationRepository.findByZoneId(zoneId);
        } else if (projectId != null) {
            observations = observationRepository.findByProjectId(projectId);
        } else {
            observations = observationRepository.findAll();
        }
        return observations.stream().map(observationMapper::toDto).collect(Collectors.toList());
    }

    public ObservationDto update(UUID id, ObservationDto dto) {
        Observation observation = observationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Observation not found"));
        if (dto.getProjectId() != null && !dto.getProjectId().equals(observation.getProject().getId())) {
            Project project = projectRepository.findById(dto.getProjectId())
                    .orElseThrow(() -> new NotFoundException("Project not found"));
            observation.setProject(project);
        }
        if (dto.getZoneId() != null && !dto.getZoneId().equals(observation.getZone().getId())) {
            Zone zone = zoneRepository.findById(dto.getZoneId())
                    .orElseThrow(() -> new NotFoundException("Zone not found"));
            observation.setZone(zone);
        }
        observation.setTitle(dto.getTitle());
        observation.setDescription(dto.getDescription());
        observation.setSeverity(dto.getSeverity());
        observation.setObservedAt(dto.getObservedAt());
        observation.setAuthor(dto.getAuthor());
        return observationMapper.toDto(observation);
    }

    public void delete(UUID id) {
        if (!observationRepository.existsById(id)) {
            throw new NotFoundException("Observation not found");
        }
        observationRepository.deleteById(id);
    }
}

