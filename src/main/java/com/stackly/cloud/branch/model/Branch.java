package com.stackly.cloud.branch.model;

import com.stackly.cloud.common.abstracts.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;

import java.util.UUID;


@Entity
@Table(name = "branches")
@SQLRestriction("is_deleted = false")
@Getter
@Setter
@NoArgsConstructor
public class Branch extends BaseEntity {

    @Column(name = "branch_name", nullable = false, length = 255)
    private String branchName;


    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "code", nullable = false, unique = true, length = 255)
    private String code;

    @Column(name = "organization_id", nullable = false)
    private UUID organizationId;

    @Column(name = "city", nullable = false, length = 255)
    private String city;

    @Column(name = "country", nullable = false, length = 100)
    private String country;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "phone_number", length = 10)
    private String phoneNumber;
}
