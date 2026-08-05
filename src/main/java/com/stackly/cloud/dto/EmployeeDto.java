package com.stackly.cloud.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.List;

public record EmployeeDto(
        Long id,
        
        @NotBlank(message = "First name is mandatory")
        String firstName,
        
        @NotBlank(message = "Last name is mandatory")
        String lastName,
        
        @Email(message = "Email should be valid")
        @NotBlank(message = "Email is mandatory")
        String email,
        
        String phoneNumber,
        String gender,
        LocalDate dateOfBirth,
        
        EmploymentDetailDto employmentDetail,
        List<DocumentDto> documents,
        List<SkillDto> skills
) {}
