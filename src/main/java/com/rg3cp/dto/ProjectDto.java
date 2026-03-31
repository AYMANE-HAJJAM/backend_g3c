package com.rg3cp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.UUID;

@Data
public class ProjectDto {

    private UUID id;

    private String code;

    @NotBlank
    private String name;

    private String description;
}

