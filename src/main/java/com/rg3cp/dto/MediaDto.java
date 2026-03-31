package com.rg3cp.dto;

import com.rg3cp.domain.enums.MediaCategory;
import com.rg3cp.domain.enums.MediaType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class MediaDto {

    private UUID id;
    private String code;

    @NotNull
    private UUID projectId;

    private UUID zoneId;

    private MediaType type;

    private MediaCategory category;

    @NotBlank
    private String url;

    @NotBlank
    private String publicId;
}

