package com.stackly.cloud.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    private String phoneNumber;

    private String gender;

    private LocalDate dateOfBirth;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private EmploymentDetail employmentDetail;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<Document> documents = new ArrayList<>();

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<Skill> skills = new ArrayList<>();

    public void setEmploymentDetail(EmploymentDetail employmentDetail) {
        if (employmentDetail == null) {
            if (this.employmentDetail != null) {
                this.employmentDetail.setEmployee(null);
            }
        } else {
            employmentDetail.setEmployee(this);
        }
        this.employmentDetail = employmentDetail;
    }

    public void addDocument(Document document) {
        documents.add(document);
        document.setEmployee(this);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
        document.setEmployee(null);
    }

    public void addSkill(Skill skill) {
        skills.add(skill);
        skill.setEmployee(this);
    }

    public void removeSkill(Skill skill) {
        skills.remove(skill);
        skill.setEmployee(null);
    }
}