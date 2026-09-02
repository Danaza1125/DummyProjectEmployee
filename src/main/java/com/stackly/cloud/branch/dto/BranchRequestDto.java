package com.stackly.cloud.branch.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.UUID;


public record BranchRequestDto(

        @NotBlank(message = "Branch name is mandatory")
        @Size(max = 255, message = "Branch name must not exceed 255 characters")
        String branchName,

        @NotBlank(message = "Code is mandatory")
        @Size(max = 255, message = "Code must not exceed 255 characters")
        String code,

        UUID organizationId,

        @Size(max = 50, message = "Organization code must not exceed 50 characters")
        String organizationCode,

        @NotBlank(message = "City is mandatory")
        @Size(max = 255, message = "City must not exceed 255 characters")
        String city,

        @NotBlank(message = "Country is mandatory")
        @Size(max = 100, message = "Country must not exceed 100 characters")
        String country,

        @NotBlank(message = "Status is mandatory")
        @Pattern(regexp = "ACTIVE|INACTIVE", message = "Status must be ACTIVE or INACTIVE")
        String status,

        @Size(max = 255, message = "Address must not exceed 255 characters")
        String address,

        @Pattern(regexp = "[0-9]{10}", message = "Phone number must be exactly 10 digits")
        String phoneNumber
) {
}
