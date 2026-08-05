package com.stackly.cloud.repository;

import com.stackly.cloud.model.EmploymentDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmploymentDetailRepository extends JpaRepository<EmploymentDetail, Long> {
}
