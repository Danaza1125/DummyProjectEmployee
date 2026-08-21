//package com.stackly.cloud.repository;
//
//import com.stackly.cloud.model.Employee;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//@Repository
//public interface EmployeeRepository extends JpaRepository<Employee, Long> {
//}

package com.stackly.cloud.repository;

import com.stackly.cloud.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT DISTINCT e FROM Employee e JOIN e.skills s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :skill, '%'))")
    List<Employee> findBySkillNameContainingIgnoreCase(@Param("skill") String skill);

    List<Employee> findByCreatedAtGreaterThanEqual(LocalDateTime cutoff);

}