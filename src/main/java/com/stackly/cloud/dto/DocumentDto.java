package com.stackly.cloud.dto;

import java.time.LocalDateTime;

public record DocumentDto(
        Long id,
        String documentType,
        String documentName,
        String documentUrl,
        LocalDateTime uploadDate
) {}
