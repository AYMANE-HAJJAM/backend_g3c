package com.rg3cp.service;

import com.rg3cp.domain.entity.Project;
import com.rg3cp.domain.entity.Zone;
import com.rg3cp.dto.ZoneDto;
import com.rg3cp.exception.NotFoundException;
import com.rg3cp.mapper.ZoneMapper;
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
public class ZoneService {

    private final ZoneRepository zoneRepository;
    private final ProjectRepository projectRepository;
    private final CodeGenerator codeGenerator;
    private final ZoneMapper zoneMapper;

    public ZoneDto create(ZoneDto dto) {
        Zone zone = new Zone();
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new NotFoundException("Project not found"));
        zone.setProject(project);
        if (dto.getParentZoneId() != null) {
            Zone parent = zoneRepository.findById(dto.getParentZoneId())
                    .orElseThrow(() -> new NotFoundException("Parent zone not found"));
            zone.setParentZone(parent);
        }
        zone.setName(dto.getName());
        zone.setDescription(dto.getDescription());
        zone.setType(dto.getType());
        zone.setHeritageSensitivity(dto.getHeritageSensitivity());
        zone.setCode(codeGenerator.generate(EntityCodeType.ZONE));
        Zone saved = zoneRepository.save(zone);
        return zoneMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public ZoneDto get(UUID id) {
        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Zone not found"));
        return zoneMapper.toDto(zone);
    }

    @Transactional(readOnly = true)
    public List<ZoneDto> list(UUID projectId) {
        List<Zone> zones = projectId != null
                ? zoneRepository.findByProjectId(projectId)
                : zoneRepository.findAll();
        return zones.stream().map(zoneMapper::toDto).collect(Collectors.toList());
    }

    public ZoneDto update(UUID id, ZoneDto dto) {
        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Zone not found"));
        if (dto.getProjectId() != null && !dto.getProjectId().equals(zone.getProject().getId())) {
            Project project = projectRepository.findById(dto.getProjectId())
                    .orElseThrow(() -> new NotFoundException("Project not found"));
            zone.setProject(project);
        }
        if (dto.getParentZoneId() != null) {
            Zone parent = zoneRepository.findById(dto.getParentZoneId())
                    .orElseThrow(() -> new NotFoundException("Parent zone not found"));
            zone.setParentZone(parent);
        } else {
            zone.setParentZone(null);
        }
        zone.setName(dto.getName());
        zone.setDescription(dto.getDescription());
        zone.setType(dto.getType());
        zone.setHeritageSensitivity(dto.getHeritageSensitivity());
        return zoneMapper.toDto(zone);
    }

    public void delete(UUID id) {
        if (!zoneRepository.existsById(id)) {
            throw new NotFoundException("Zone not found");
        }
        zoneRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Zone getEntity(UUID id) {
        return zoneRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Zone not found"));
    }
}

