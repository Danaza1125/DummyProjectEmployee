
package com.stackly.cloud.service;

import com.stackly.cloud.dto.DocumentDto;
import com.stackly.cloud.dto.EmployeeDto;
import com.stackly.cloud.dto.EmploymentDetailDto;
import com.stackly.cloud.dto.SkillDto;
import com.stackly.cloud.model.Document;
import com.stackly.cloud.model.Employee;
import com.stackly.cloud.model.EmploymentDetail;
import com.stackly.cloud.model.Skill;
import com.stackly.cloud.repository.DocumentRepository;
import com.stackly.cloud.repository.EmployeeRepository;
import com.stackly.cloud.repository.SkillRepository;
// NEW: SLF4J logging imports
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;
    private final DocumentRepository documentRepository;
    private final SkillRepository skillRepository;

    public EmployeeService(EmployeeRepository employeeRepository,
                           DocumentRepository documentRepository,
                           SkillRepository skillRepository) {
        this.employeeRepository = employeeRepository;
        this.documentRepository = documentRepository;
        this.skillRepository = skillRepository;
    }

    @Transactional
    public EmployeeDto createEmployee(EmployeeDto dto) {
        log.info("Creating employee with email={}", dto.email());
        Employee employee = new Employee();
        employee.setFirstName(dto.firstName());
        employee.setLastName(dto.lastName());
        employee.setEmail(dto.email());
        employee.setPhoneNumber(dto.phoneNumber());
        employee.setGender(dto.gender());
        employee.setDateOfBirth(dto.dateOfBirth());

        Employee saved = employeeRepository.save(employee);
        log.info("Employee created with id={}", saved.getId());
        return mapToDto(saved);
    }

    @Transactional(readOnly = true)
    public List<EmployeeDto> getAllEmployees() {
        log.info("Fetching all employees");
        List<EmployeeDto> result = employeeRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
        log.info("Fetched {} employees", result.size());
        return result;
    }

    @Transactional(readOnly = true)
    public EmployeeDto getEmployeeById(Long id) {
        log.info("Fetching employee id={}", id);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Employee not found id={}", id);
                    return new RuntimeException("Employee not found");
                });
        return mapToDto(employee);
    }

    @Transactional
    public EmployeeDto updateEmploymentDetails(Long employeeId, EmploymentDetailDto detailDto) {
        log.info("Updating employment details for employeeId={}", employeeId);
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> {
                    log.warn("Employee not found id={}", employeeId);
                    return new RuntimeException("Employee not found");
                });

        EmploymentDetail detail = employee.getEmploymentDetail();
        if (detail == null) {
            detail = new EmploymentDetail();
        }

        detail.setJobTitle(detailDto.jobTitle());
        detail.setDepartment(detailDto.department());
        detail.setHireDate(detailDto.hireDate());
        detail.setEmploymentType(detailDto.employmentType());
        detail.setSalary(detailDto.salary());

        employee.setEmploymentDetail(detail);

        EmployeeDto result = mapToDto(employeeRepository.save(employee));
        log.info("Employment details updated for employeeId={}", employeeId);
        return result;
    }

    @Transactional
    public EmployeeDto addDocument(Long employeeId, DocumentDto docDto) {
        log.info("Adding document '{}' for employeeId={}", docDto.documentName(), employeeId);
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> {
                    log.warn("Employee not found id={}", employeeId);
                    return new RuntimeException("Employee not found");
                });

        Document document = new Document();
        document.setDocumentType(docDto.documentType());
        document.setDocumentName(docDto.documentName());
        document.setDocumentUrl(docDto.documentUrl());

        employee.addDocument(document);
        employeeRepository.save(employee);
        log.info("Document added for employeeId={}", employeeId);

        return mapToDto(employee);
    }

    @Transactional
    public EmployeeDto addSkill(Long employeeId, SkillDto skillDto) {
        log.info("Adding skill '{}' for employeeId={}", skillDto.name(), employeeId);
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> {
                    log.warn("Employee not found id={}", employeeId);
                    return new RuntimeException("Employee not found");
                });

        Skill skill = new Skill();
        skill.setName(skillDto.name());
        skill.setLevel(skillDto.level());
        skill.setCertificationName(skillDto.certificationName());
        skill.setIssueDate(skillDto.issueDate());

        employee.addSkill(skill);
        employeeRepository.save(employee);
        log.info("Skill added for employeeId={}", employeeId);

        return mapToDto(employee);
    }


    @Transactional(readOnly = true)
    public List<EmployeeDto> searchEmployeesBySkill(String skill) {
        log.info("Searching employees by skill='{}'", skill);
        List<EmployeeDto> result = employeeRepository.findBySkillNameContainingIgnoreCase(skill).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
        log.info("Found {} employees with skill='{}'", result.size(), skill);
        return result;
    }


    @Transactional(readOnly = true)
    public List<SkillDto> getSkillsByEmployeeId(Long employeeId) {
        log.info("Fetching skills for employeeId={}", employeeId);
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> {
                    log.warn("Employee not found id={}", employeeId);
                    return new RuntimeException("Employee not found");
                });
        List<SkillDto> skills = employee.getSkills().stream()
                .map(s -> new SkillDto(s.getId(), s.getName(), s.getLevel(), s.getCertificationName(), s.getIssueDate()))
                .collect(Collectors.toList());
        log.info("Found {} skills for employeeId={}", skills.size(), employeeId);
        return skills;
    }


    @Transactional(readOnly = true)
    public List<EmployeeDto> getRecentlyAddedEmployees(int days) {
        log.info("Fetching employees added in the last {} days", days);
        LocalDateTime cutoff = LocalDateTime.now().minusDays(days);
        List<EmployeeDto> result = employeeRepository.findByCreatedAtGreaterThanEqual(cutoff).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
        log.info("Found {} employees added in the last {} days", result.size(), days);
        return result;
    }


    @Transactional(readOnly = true)
    public boolean employeeExists(Long employeeId) {
        log.info("Checking existence for employeeId={}", employeeId);
        boolean exists = employeeRepository.existsById(employeeId);
        log.info("Existence check for employeeId={} -> {}", employeeId, exists);
        return exists;
    }

    private EmployeeDto mapToDto(Employee e) {
        EmploymentDetailDto detailDto = null;
        if (e.getEmploymentDetail() != null) {
            var d = e.getEmploymentDetail();
            detailDto = new EmploymentDetailDto(d.getId(), d.getJobTitle(), d.getDepartment(), d.getHireDate(), d.getEmploymentType(), d.getSalary());
        }

        List<DocumentDto> docDtos = e.getDocuments().stream()
                .map(doc -> new DocumentDto(doc.getId(), doc.getDocumentType(), doc.getDocumentName(), doc.getDocumentUrl(), doc.getUploadDate()))
                .collect(Collectors.toList());

        List<SkillDto> skillDtos = e.getSkills().stream()
                .map(s -> new SkillDto(s.getId(), s.getName(), s.getLevel(), s.getCertificationName(), s.getIssueDate()))
                .collect(Collectors.toList());

        return new EmployeeDto(
                e.getId(), e.getFirstName(), e.getLastName(), e.getEmail(),
                e.getPhoneNumber(), e.getGender(), e.getDateOfBirth(),
                detailDto, docDtos, skillDtos
        );
    }
}