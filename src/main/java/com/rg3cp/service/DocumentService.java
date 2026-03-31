package com.rg3cp.service;

import com.rg3cp.domain.entity.Document;
import com.rg3cp.domain.entity.Project;
import com.rg3cp.domain.entity.Zone;
import com.rg3cp.dto.DocumentDto;
import com.rg3cp.exception.NotFoundException;
import com.rg3cp.mapper.DocumentMapper;
import com.rg3cp.repository.DocumentRepository;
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
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final ProjectRepository projectRepository;
    private final ZoneRepository zoneRepository;
    private final CodeGenerator codeGenerator;
    private final DocumentMapper documentMapper;

    public DocumentDto create(DocumentDto dto) {
        Document document = new Document();
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new NotFoundException("Project not found"));
        document.setProject(project);
        if (dto.getZoneId() != null) {
            Zone zone = zoneRepository.findById(dto.getZoneId())
                    .orElseThrow(() -> new NotFoundException("Zone not found"));
            document.setZone(zone);
        }
        document.setType(dto.getType());
        document.setTitle(dto.getTitle());
        document.setUrl(dto.getUrl());
        document.setPublicId(dto.getPublicId());
        document.setVersion(dto.getVersion());
        document.setCode(codeGenerator.generate(EntityCodeType.DOCUMENT));
        Document saved = documentRepository.save(document);
        return documentMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public DocumentDto get(UUID id) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Document not found"));
        return documentMapper.toDto(document);
    }

    @Transactional(readOnly = true)
    public List<DocumentDto> list(UUID projectId, UUID zoneId) {
        List<Document> docs;
        if (zoneId != null) {
            docs = documentRepository.findByZoneId(zoneId);
        } else if (projectId != null) {
            docs = documentRepository.findByProjectId(projectId);
        } else {
            docs = documentRepository.findAll();
        }
        return docs.stream().map(documentMapper::toDto).collect(Collectors.toList());
    }

    public DocumentDto update(UUID id, DocumentDto dto) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Document not found"));
        if (dto.getProjectId() != null && !dto.getProjectId().equals(document.getProject().getId())) {
            Project project = projectRepository.findById(dto.getProjectId())
                    .orElseThrow(() -> new NotFoundException("Project not found"));
            document.setProject(project);
        }
        if (dto.getZoneId() != null) {
            Zone zone = zoneRepository.findById(dto.getZoneId())
                    .orElseThrow(() -> new NotFoundException("Zone not found"));
            document.setZone(zone);
        } else {
            document.setZone(null);
        }
        document.setType(dto.getType());
        document.setTitle(dto.getTitle());
        document.setUrl(dto.getUrl());
        document.setPublicId(dto.getPublicId());
        document.setVersion(dto.getVersion());
        return documentMapper.toDto(document);
    }

    public void delete(UUID id) {
        if (!documentRepository.existsById(id)) {
            throw new NotFoundException("Document not found");
        }
        documentRepository.deleteById(id);
    }
}

