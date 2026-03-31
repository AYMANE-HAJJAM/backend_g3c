package com.rg3cp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class InterventionDto {

    private UUID id;
    private String code;

    @NotNull
    private UUID projectId;

    @NotNull
    private UUID zoneId;

    @NotNull
    private UUID decisionId;

    @NotBlank
    private String title;

    private String description;

    private LocalDate plannedDate;

    private LocalDate executedDate;
}

