package com.rg3cp.dto;

import com.rg3cp.domain.enums.DocumentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class DocumentDto {

    private UUID id;
    private String code;

    @NotNull
    private UUID projectId;

    private UUID zoneId;

    private DocumentType type;

    @NotBlank
    private String title;

    @NotBlank
    private String url;

    @NotBlank
    private String publicId;

    private String version;
}

