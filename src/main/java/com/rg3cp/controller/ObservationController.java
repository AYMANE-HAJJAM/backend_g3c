package com.rg3cp.controller;

import com.rg3cp.dto.ObservationDto;
import com.rg3cp.service.ObservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/observations")
@RequiredArgsConstructor
public class ObservationController {

    private final ObservationService observationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ObservationDto create(@Valid @RequestBody ObservationDto dto) {
        return observationService.create(dto);
    }

    @GetMapping("/{id}")
    public ObservationDto get(@PathVariable UUID id) {
        return observationService.get(id);
    }

    @GetMapping
    public List<ObservationDto> list(@RequestParam(required = false) UUID projectId,
                                     @RequestParam(required = false) UUID zoneId) {
        return observationService.list(projectId, zoneId);
    }

    @PutMapping("/{id}")
    public ObservationDto update(@PathVariable UUID id, @Valid @RequestBody ObservationDto dto) {
        return observationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        observationService.delete(id);
    }
}

