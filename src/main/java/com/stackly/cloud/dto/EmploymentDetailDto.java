package com.stackly.cloud.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmploymentDetailDto(
        Long id,
        String jobTitle,
        String department,
        LocalDate hireDate,
        String employmentType,
        BigDecimal salary
) {}
