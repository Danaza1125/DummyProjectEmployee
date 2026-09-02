package com.stackly.cloud.branch.service;

import com.stackly.cloud.branch.dto.BranchRequestDto;
import com.stackly.cloud.branch.dto.BranchResponseDto;
import com.stackly.cloud.branch.model.Branch;
import com.stackly.cloud.branch.repository.BranchRepository;
import com.stackly.cloud.branch.repository.OrganizationLookup;
import com.stackly.cloud.common.abstracts.AbstractService;
import com.stackly.cloud.common.exception.BadRequestException;
import com.stackly.cloud.common.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class BranchService extends AbstractService<Branch, UUID, BranchRequestDto, BranchResponseDto> {

    private final BranchRepository branchRepository;
    private final OrganizationLookup organizationLookup;

    public BranchService(BranchRepository repository, OrganizationLookup organizationLookup) {
        super(repository, "Branch");
        this.branchRepository = repository;
        this.organizationLookup = organizationLookup;
    }

    @Transactional(readOnly = true)
    public BranchResponseDto findByCode(String code) {
        return toDto(getByCode(code));
    }

    @Transactional
    public BranchResponseDto updateByCode(String code, BranchRequestDto dto) {
        return update(getByCode(code).getId(), dto);
    }

    @Transactional
    public void deleteByCode(String code) {
        delete(getByCode(code).getId());
    }

    private Branch getByCode(String code) {
        return branchRepository.findByCodeIgnoreCase(code)
                .orElseThrow(() -> new ResourceNotFoundException("Branch not found with code: " + code));
    }

    @Override
    protected Branch toEntity(BranchRequestDto dto) {
        Branch branch = new Branch();
        updateEntityFromDto(branch, dto);
        return branch;
    }

    @Override
    protected void updateEntityFromDto(Branch branch, BranchRequestDto dto) {
        branch.setBranchName(dto.branchName());
        branch.setName(dto.branchName());
        branch.setCode(dto.code());
        branch.setOrganizationId(resolveOrganizationId(dto));
        branch.setCity(dto.city());
        branch.setCountry(dto.country());
        branch.setStatus(dto.status());
        branch.setAddress(dto.address());
        branch.setPhoneNumber(dto.phoneNumber());
    }

    @Override
    protected BranchResponseDto toDto(Branch branch) {
        return new BranchResponseDto(
                branch.getId(),
                branch.getBranchName(),
                branch.getCode(),
                branch.getOrganizationId(),
                branch.getCity(),
                branch.getCountry(),
                branch.getStatus(),
                branch.getAddress(),
                branch.getPhoneNumber(),
                branch.getCreatedAt(),
                branch.getCreatedBy(),
                branch.getUpdatedAt(),
                branch.getUpdatedBy()
        );
    }

    @Override
    protected void beforeCreate(Branch branch, BranchRequestDto dto) {
        if (branchRepository.existsByCode(dto.code())) {
            throw new BadRequestException("Branch code already in use: " + dto.code());
        }
    }

    @Override
    protected void beforeUpdate(Branch branch, BranchRequestDto dto) {
        if (branchRepository.existsByCodeAndIdNot(dto.code(), branch.getId())) {
            throw new BadRequestException("Branch code already in use: " + dto.code());
        }
    }

    private UUID resolveOrganizationId(BranchRequestDto dto) {
        boolean hasId = dto.organizationId() != null;
        boolean hasCode = dto.organizationCode() != null && !dto.organizationCode().isBlank();

        if (hasId && hasCode) {
            throw new BadRequestException("Provide either organizationId or organizationCode, not both");
        }
        if (!hasId && !hasCode) {
            throw new BadRequestException("Either organizationId or organizationCode is mandatory");
        }

        if (hasId) {
            if (!organizationLookup.exists(dto.organizationId())) {
                throw new BadRequestException("Organization not found with id: " + dto.organizationId());
            }
            return dto.organizationId();
        }

        return organizationLookup.findIdByCode(dto.organizationCode())
                .orElseThrow(() -> new BadRequestException(
                        "Organization not found with code: " + dto.organizationCode()));
    }
}
