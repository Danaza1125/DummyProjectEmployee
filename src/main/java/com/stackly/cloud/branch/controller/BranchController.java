package com.stackly.cloud.branch.controller;

import com.stackly.cloud.branch.dto.BranchRequestDto;
import com.stackly.cloud.branch.dto.BranchResponseDto;
import com.stackly.cloud.branch.model.Branch;
import com.stackly.cloud.branch.service.BranchService;
import com.stackly.cloud.common.abstracts.AbstractController;
import com.stackly.cloud.common.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;


@RestController
@RequestMapping("/api/branches")
public class BranchController
        extends AbstractController<Branch, UUID, BranchRequestDto, BranchResponseDto> {

    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        super(branchService);
        this.branchService = branchService;
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<BranchResponseDto>> findByCode(@PathVariable String code) {
        return ResponseEntity.ok(ApiResponse.ok(branchService.findByCode(code)));
    }

    @PutMapping("/code/{code}")
    public ResponseEntity<ApiResponse<BranchResponseDto>> updateByCode(
            @PathVariable String code,
            @Valid @RequestBody BranchRequestDto dto) {
        return ResponseEntity.ok(ApiResponse.ok("Updated successfully", branchService.updateByCode(code, dto)));
    }

    @DeleteMapping("/code/{code}")
    public ResponseEntity<ApiResponse<Void>> deleteByCode(@PathVariable String code) {
        branchService.deleteByCode(code);
        return ResponseEntity.ok(ApiResponse.ok("Deleted successfully", null));
    }
}
