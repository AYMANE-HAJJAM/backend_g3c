package com.rg3cp.service;

import com.rg3cp.domain.entity.Actor;
import com.rg3cp.domain.entity.Document;
import com.rg3cp.domain.entity.LabTest;
import com.rg3cp.domain.entity.Material;
import com.rg3cp.domain.entity.Zone;
import com.rg3cp.dto.LabTestDto;
import com.rg3cp.exception.NotFoundException;
import com.rg3cp.mapper.LabTestMapper;
import com.rg3cp.repository.LabTestRepository;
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
public class LabTestService {

    private final LabTestRepository labTestRepository;
    private final ZoneRepository zoneRepository;
    private final CodeGenerator codeGenerator;
    private final LabTestMapper labTestMapper;

    // These repositories would be needed for full linkage; kept simple for MVP
    private final com.rg3cp.repository.MaterialRepository materialRepository = null;
    private final com.rg3cp.repository.ActorRepository actorRepository = null;
    private final com.rg3cp.repository.DocumentRepository documentRepository = null;

    public LabTestDto create(LabTestDto dto) {
        Zone zone = zoneRepository.findById(dto.getZoneId())
                .orElseThrow(() -> new NotFoundException("Zone not found"));
        LabTest labTest = new LabTest();
        labTest.setZone(zone);
        labTest.setType(dto.getType());
        labTest.setResult(dto.getResult());
        labTest.setCode(codeGenerator.generate(EntityCodeType.LAB_TEST));
        LabTest saved = labTestRepository.save(labTest);
        return labTestMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public LabTestDto get(UUID id) {
        LabTest labTest = labTestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Lab test not found"));
        return labTestMapper.toDto(labTest);
    }

    @Transactional(readOnly = true)
    public List<LabTestDto> list(UUID zoneId) {
        List<LabTest> tests = zoneId != null
                ? labTestRepository.findByZoneId(zoneId)
                : labTestRepository.findAll();
        return tests.stream().map(labTestMapper::toDto).collect(Collectors.toList());
    }

    public LabTestDto update(UUID id, LabTestDto dto) {
        LabTest labTest = labTestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Lab test not found"));
        if (dto.getZoneId() != null && !dto.getZoneId().equals(labTest.getZone().getId())) {
            Zone zone = zoneRepository.findById(dto.getZoneId())
                    .orElseThrow(() -> new NotFoundException("Zone not found"));
            labTest.setZone(zone);
        }
        labTest.setType(dto.getType());
        labTest.setResult(dto.getResult());
        return labTestMapper.toDto(labTest);
    }

    public void delete(UUID id) {
        if (!labTestRepository.existsById(id)) {
            throw new NotFoundException("Lab test not found");
        }
        labTestRepository.deleteById(id);
    }
}

