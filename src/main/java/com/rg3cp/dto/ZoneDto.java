package com.rg3cp.dto;

import com.rg3cp.domain.enums.HeritageSensitivity;
import com.rg3cp.domain.enums.ZoneType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class ZoneDto {

    private UUID id;
    private String code;

    @NotNull
    private UUID projectId;

    private UUID parentZoneId;

    @NotBlank
    private String name;

    private String description;

    @NotNull
    private ZoneType type;

    private HeritageSensitivity heritageSensitivity;
}

