package com.stackly.cloud.common.abstracts;

import com.stackly.cloud.common.response.PageResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BaseService<ID, REQ, RES> {

    RES create(REQ dto);

    RES update(ID id, REQ dto);

    RES findById(ID id);

    PageResponse<RES> findAll(Pageable pageable);

    List<RES> findAll();

    // Soft delete
    void delete(ID id);
}
