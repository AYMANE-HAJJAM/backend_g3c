package com.rg3cp.controller;

import com.rg3cp.dto.InterventionDto;
import com.rg3cp.service.InterventionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/interventions")
@RequiredArgsConstructor
public class InterventionController {

    private final InterventionService interventionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InterventionDto create(@Valid @RequestBody InterventionDto dto) {
        return interventionService.create(dto);
    }

    @GetMapping("/{id}")
    public InterventionDto get(@PathVariable UUID id) {
        return interventionService.get(id);
    }

    @GetMapping
    public List<InterventionDto> list(@RequestParam(required = false) UUID projectId,
                                      @RequestParam(required = false) UUID zoneId,
                                      @RequestParam(required = false) UUID decisionId) {
        return interventionService.list(projectId, zoneId, decisionId);
    }

    @PutMapping("/{id}")
    public InterventionDto update(@PathVariable UUID id, @Valid @RequestBody InterventionDto dto) {
        return interventionService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        interventionService.delete(id);
    }
}

