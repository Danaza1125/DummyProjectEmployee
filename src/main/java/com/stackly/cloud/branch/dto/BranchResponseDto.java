package com.stackly.cloud.branch.dto;

import java.time.LocalDate;
import java.util.UUID;

public record BranchResponseDto(
        UUID id,
        String branchName,
        String code,
        UUID organizationId,
        String city,
        String country,
        String status,
        String address,
        String phoneNumber,
        LocalDate createdAt,
        String createdBy,
        LocalDate updatedAt,
        String updatedBy
) {
}
