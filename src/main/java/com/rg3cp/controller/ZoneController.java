package com.rg3cp.controller;

import com.rg3cp.dto.ZoneDto;
import com.rg3cp.service.ZoneService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/zones")
@RequiredArgsConstructor
public class ZoneController {

    private final ZoneService zoneService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ZoneDto create(@Valid @RequestBody ZoneDto dto) {
        return zoneService.create(dto);
    }

    @GetMapping("/{id}")
    public ZoneDto get(@PathVariable UUID id) {
        return zoneService.get(id);
    }

    @GetMapping
    public List<ZoneDto> list(@RequestParam(required = false) UUID projectId) {
        return zoneService.list(projectId);
    }

    @PutMapping("/{id}")
    public ZoneDto update(@PathVariable UUID id, @Valid @RequestBody ZoneDto dto) {
        return zoneService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        zoneService.delete(id);
    }
}

