package com.rg3cp.controller;

import com.rg3cp.dto.MediaDto;
import com.rg3cp.service.MediaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/media")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MediaDto create(@Valid @RequestBody MediaDto dto) {
        return mediaService.create(dto);
    }

    @GetMapping("/{id}")
    public MediaDto get(@PathVariable UUID id) {
        return mediaService.get(id);
    }

    @GetMapping
    public List<MediaDto> list(@RequestParam(required = false) UUID projectId,
                               @RequestParam(required = false) UUID zoneId) {
        return mediaService.list(projectId, zoneId);
    }

    @PutMapping("/{id}")
    public MediaDto update(@PathVariable UUID id, @Valid @RequestBody MediaDto dto) {
        return mediaService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        mediaService.delete(id);
    }
}

