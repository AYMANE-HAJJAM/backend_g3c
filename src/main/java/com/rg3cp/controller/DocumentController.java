package com.rg3cp.controller;

import com.rg3cp.dto.DocumentDto;
import com.rg3cp.service.DocumentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentDto create(@Valid @RequestBody DocumentDto dto) {
        return documentService.create(dto);
    }

    @GetMapping("/{id}")
    public DocumentDto get(@PathVariable UUID id) {
        return documentService.get(id);
    }

    @GetMapping
    public List<DocumentDto> list(@RequestParam(required = false) UUID projectId,
                                  @RequestParam(required = false) UUID zoneId) {
        return documentService.list(projectId, zoneId);
    }

    @PutMapping("/{id}")
    public DocumentDto update(@PathVariable UUID id, @Valid @RequestBody DocumentDto dto) {
        return documentService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        documentService.delete(id);
    }
}

