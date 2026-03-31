package com.rg3cp.controller;

import com.rg3cp.dto.LabTestDto;
import com.rg3cp.service.LabTestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/lab-tests")
@RequiredArgsConstructor
public class LabTestController {

    private final LabTestService labTestService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LabTestDto create(@Valid @RequestBody LabTestDto dto) {
        return labTestService.create(dto);
    }

    @GetMapping("/{id}")
    public LabTestDto get(@PathVariable UUID id) {
        return labTestService.get(id);
    }

    @GetMapping
    public List<LabTestDto> list(@RequestParam(required = false) UUID zoneId) {
        return labTestService.list(zoneId);
    }

    @PutMapping("/{id}")
    public LabTestDto update(@PathVariable UUID id, @Valid @RequestBody LabTestDto dto) {
        return labTestService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        labTestService.delete(id);
    }
}

