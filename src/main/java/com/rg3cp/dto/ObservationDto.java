package com.rg3cp.dto;

import com.rg3cp.domain.enums.SeverityLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class ObservationDto {

    private UUID id;
    private String code;

    @NotNull
    private UUID projectId;

    @NotNull
    private UUID zoneId;

    private UUID elementId;

    @NotBlank
    private String title;

    private String description;

    private SeverityLevel severity;

    private LocalDateTime observedAt;

    private String author;
}

