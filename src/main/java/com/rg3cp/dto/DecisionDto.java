package com.rg3cp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class DecisionDto {

    private UUID id;
    private String code;

    @NotNull
    private UUID projectId;

    @NotNull
    private UUID zoneId;

    @NotNull
    private UUID observationId;

    @NotBlank
    private String title;

    private String description;
}

