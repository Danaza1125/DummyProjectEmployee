package com.stackly.cloud.dto;

import java.time.LocalDate;

public record SkillDto(
        Long id,
        String name,
        String level,
        String certificationName,
        LocalDate issueDate
) {}
