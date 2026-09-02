package com.stackly.cloud.common.abstracts;

import com.stackly.cloud.common.response.ApiResponse;
import com.stackly.cloud.common.response.PageResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public abstract class AbstractController<E extends BaseEntity, ID, REQ, RES> {

    protected final BaseService<ID, REQ, RES> service;

    protected AbstractController(BaseService<ID, REQ, RES> service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RES>> create(@Valid @RequestBody REQ dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Created successfully", service.create(dto)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RES>> findById(@PathVariable ID id) {
        return ResponseEntity.ok(ApiResponse.ok(service.findById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<RES>>> findAll(
            @PageableDefault(size = 20, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll(pageable)));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<RES>>> findAllUnpaged() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<RES>> update(@PathVariable ID id, @Valid @RequestBody REQ dto) {
        return ResponseEntity.ok(ApiResponse.ok("Updated successfully", service.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable ID id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Deleted successfully", null));
    }
}
