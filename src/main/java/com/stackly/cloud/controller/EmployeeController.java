
package com.stackly.cloud.controller;

import com.stackly.cloud.dto.DocumentDto;
import com.stackly.cloud.dto.EmployeeDto;
import com.stackly.cloud.dto.EmploymentDetailDto;
import com.stackly.cloud.dto.SkillDto;
import com.stackly.cloud.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Employee", description = "APIs for managing employees, their employment details, documents and skills")
@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

    private final EmployeeService employeeService;

    @Operation(summary = "Create a new employee", description = "Creates an employee record with basic personal details")

    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@Valid @RequestBody EmployeeDto employeeDto) {
        log.info("API called: createEmployee, email={}", employeeDto.email());
        try {
            EmployeeDto created = employeeService.createEmployee(employeeDto);
            log.info("API success: createEmployee, id={}", created.id());
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (Exception ex) {
            log.error("API failed: createEmployee, reason={}", ex.getMessage());
            throw ex;
        }
    }

    @Operation(summary = "Get all employees", description = "Returns the full list of employees")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "List returned successfully")
    })
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        log.info("API called: getAllEmployees");
        try {
            List<EmployeeDto> employees = employeeService.getAllEmployees();
            log.info("API success: getAllEmployees, count={}", employees.size());
            return ResponseEntity.ok(employees);
        } catch (Exception ex) {
            log.error("API failed: getAllEmployees, reason={}", ex.getMessage());
            throw ex;
        }
    }

    @Operation(summary = "Get employee by ID", description = "Returns a single employee's full details")

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long id) {
        log.info("API called: getEmployeeById, id={}", id);
        try {
            EmployeeDto employee = employeeService.getEmployeeById(id);
            log.info("API success: getEmployeeById, id={}", id);
            return ResponseEntity.ok(employee);
        } catch (Exception ex) {
            log.error("API failed: getEmployeeById, id={}, reason={}", id, ex.getMessage());
            throw ex;
        }
    }

    @Operation(summary = "Update employment details", description = "Creates or updates the employment details (job title, department, salary, etc.) for an employee")

    @PutMapping("/{id}/employment-details")
    public ResponseEntity<EmployeeDto> updateEmploymentDetails(
            @PathVariable Long id,
            @Valid @RequestBody EmploymentDetailDto detailDto) {
        log.info("API called: updateEmploymentDetails, id={}", id);
        try {
            EmployeeDto updated = employeeService.updateEmploymentDetails(id, detailDto);
            log.info("API success: updateEmploymentDetails, id={}", id);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            log.error("API failed: updateEmploymentDetails, id={}, reason={}", id, ex.getMessage());
            throw ex;
        }
    }

    @Operation(summary = "Add a document", description = "Attaches a new document (resume, ID, etc.) to an employee")

    @PostMapping("/{id}/documents")
    public ResponseEntity<EmployeeDto> addDocument(
            @PathVariable Long id,
            @Valid @RequestBody DocumentDto docDto) {
        log.info("API called: addDocument, id={}, documentName={}", id, docDto.documentName());
        try {
            EmployeeDto updated = employeeService.addDocument(id, docDto);
            log.info("API success: addDocument, id={}", id);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            log.error("API failed: addDocument, id={}, reason={}", id, ex.getMessage());
            throw ex;
        }
    }

    @Operation(summary = "Add a skill", description = "Adds a new skill/certification to an employee")

    @PostMapping("/{id}/skills")
    public ResponseEntity<EmployeeDto> addSkill(
            @PathVariable Long id,
            @Valid @RequestBody SkillDto skillDto) {
        log.info("API called: addSkill, id={}, skillName={}", id, skillDto.name());
        try {
            EmployeeDto updated = employeeService.addSkill(id, skillDto);
            log.info("API success: addSkill, id={}", id);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            log.error("API failed: addSkill, id={}, reason={}", id, ex.getMessage());
            throw ex;
        }
    }

    @Operation(summary = "Search employees by skill", description = "Returns employees who have a skill matching the given name (partial, case-insensitive match)")

    @GetMapping("/search")
    public ResponseEntity<List<EmployeeDto>> searchEmployeesBySkill(
            @Parameter(description = "Skill name to search for, e.g. 'Java'")
            @RequestParam String skill) {
        log.info("API called: searchEmployeesBySkill, skill={}", skill);
        try {
            List<EmployeeDto> results = employeeService.searchEmployeesBySkill(skill);
            log.info("API success: searchEmployeesBySkill, skill={}, count={}", skill, results.size());
            return ResponseEntity.ok(results);
        } catch (Exception ex) {
            log.error("API failed: searchEmployeesBySkill, skill={}, reason={}", skill, ex.getMessage());
            throw ex;
        }
    }


    @Operation(summary = "Get an employee's skills", description = "Returns only the list of skills for the given employee")

    @GetMapping("/{id}/skills")
    public ResponseEntity<List<SkillDto>> getSkillsByEmployeeId(@PathVariable Long id) {
        log.info("API called: getSkillsByEmployeeId, id={}", id);
        try {
            List<SkillDto> skills = employeeService.getSkillsByEmployeeId(id);
            log.info("API success: getSkillsByEmployeeId, id={}, count={}", id, skills.size());
            return ResponseEntity.ok(skills);
        } catch (Exception ex) {
            log.error("API failed: getSkillsByEmployeeId, id={}, reason={}", id, ex.getMessage());
            throw ex;
        }
    }
    @Operation(summary = "Get recently added employees", description = "Returns employees created within the last N days (default 7)")

    @GetMapping("/recently-added")
    public ResponseEntity<List<EmployeeDto>> getRecentlyAddedEmployees(
            @Parameter(description = "Number of days to look back, e.g. 7")
            @RequestParam(defaultValue = "7") int days) {
        log.info("API called: getRecentlyAddedEmployees, days={}", days);
        try {
            List<EmployeeDto> results = employeeService.getRecentlyAddedEmployees(days);
            log.info("API success: getRecentlyAddedEmployees, days={}, count={}", days, results.size());
            return ResponseEntity.ok(results);
        } catch (Exception ex) {
            log.error("API failed: getRecentlyAddedEmployees, days={}, reason={}", days, ex.getMessage());
            throw ex;
        }
    }


    @Operation(summary = "Check if an employee exists", description = "Lightweight check that returns true/false without loading the full employee object")

    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> employeeExists(@PathVariable Long id) {
        log.info("API called: employeeExists, id={}", id);
        try {
            boolean exists = employeeService.employeeExists(id);
            log.info("API success: employeeExists, id={}, exists={}", id, exists);
            return ResponseEntity.ok(exists);
        } catch (Exception ex) {
            log.error("API failed: employeeExists, id={}, reason={}", id, ex.getMessage());
            throw ex;
        }
    }
}