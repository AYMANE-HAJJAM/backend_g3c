package com.rg3cp.controller;

import com.rg3cp.dto.DecisionDto;
import com.rg3cp.service.DecisionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/decisions")
@RequiredArgsConstructor
public class DecisionController {

    private final DecisionService decisionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DecisionDto create(@Valid @RequestBody DecisionDto dto) {
        return decisionService.create(dto);
    }

    @GetMapping("/{id}")
    public DecisionDto get(@PathVariable UUID id) {
        return decisionService.get(id);
    }

    @GetMapping
    public List<DecisionDto> list(@RequestParam(required = false) UUID projectId,
                                  @RequestParam(required = false) UUID zoneId,
                                  @RequestParam(required = false) UUID observationId) {
        return decisionService.list(projectId, zoneId, observationId);
    }

    @PutMapping("/{id}")
    public DecisionDto update(@PathVariable UUID id, @Valid @RequestBody DecisionDto dto) {
        return decisionService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        decisionService.delete(id);
    }
}

