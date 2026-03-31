package com.rg3cp.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class LabTestDto {

    private UUID id;
    private String code;

    @NotNull
    private UUID zoneId;

    private UUID materialId;

    private String type;

    private UUID laboratoryId;

    private String result;

    private UUID documentId;
}

