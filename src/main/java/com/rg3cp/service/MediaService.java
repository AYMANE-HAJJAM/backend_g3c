package com.rg3cp.service;

import com.rg3cp.domain.entity.Media;
import com.rg3cp.domain.entity.Project;
import com.rg3cp.domain.entity.Zone;
import com.rg3cp.dto.MediaDto;
import com.rg3cp.exception.NotFoundException;
import com.rg3cp.mapper.MediaMapper;
import com.rg3cp.repository.MediaRepository;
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
public class MediaService {

    private final MediaRepository mediaRepository;
    private final ProjectRepository projectRepository;
    private final ZoneRepository zoneRepository;
    private final CodeGenerator codeGenerator;
    private final MediaMapper mediaMapper;

    public MediaDto create(MediaDto dto) {
        Media media = new Media();
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new NotFoundException("Project not found"));
        media.setProject(project);
        if (dto.getZoneId() != null) {
            Zone zone = zoneRepository.findById(dto.getZoneId())
                    .orElseThrow(() -> new NotFoundException("Zone not found"));
            media.setZone(zone);
        }
        media.setType(dto.getType());
        media.setCategory(dto.getCategory());
        media.setUrl(dto.getUrl());
        media.setPublicId(dto.getPublicId());
        media.setCode(codeGenerator.generate(EntityCodeType.MEDIA));
        Media saved = mediaRepository.save(media);
        return mediaMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public MediaDto get(UUID id) {
        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Media not found"));
        return mediaMapper.toDto(media);
    }

    @Transactional(readOnly = true)
    public List<MediaDto> list(UUID projectId, UUID zoneId) {
        List<Media> media;
        if (zoneId != null) {
            media = mediaRepository.findByZoneId(zoneId);
        } else if (projectId != null) {
            media = mediaRepository.findByProjectId(projectId);
        } else {
            media = mediaRepository.findAll();
        }
        return media.stream().map(mediaMapper::toDto).collect(Collectors.toList());
    }

    public MediaDto update(UUID id, MediaDto dto) {
        Media media = mediaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Media not found"));
        if (dto.getProjectId() != null && !dto.getProjectId().equals(media.getProject().getId())) {
            Project project = projectRepository.findById(dto.getProjectId())
                    .orElseThrow(() -> new NotFoundException("Project not found"));
            media.setProject(project);
        }
        if (dto.getZoneId() != null) {
            Zone zone = zoneRepository.findById(dto.getZoneId())
                    .orElseThrow(() -> new NotFoundException("Zone not found"));
            media.setZone(zone);
        } else {
            media.setZone(null);
        }
        media.setType(dto.getType());
        media.setCategory(dto.getCategory());
        media.setUrl(dto.getUrl());
        media.setPublicId(dto.getPublicId());
        return mediaMapper.toDto(media);
    }

    public void delete(UUID id) {
        if (!mediaRepository.existsById(id)) {
            throw new NotFoundException("Media not found");
        }
        mediaRepository.deleteById(id);
    }
}

