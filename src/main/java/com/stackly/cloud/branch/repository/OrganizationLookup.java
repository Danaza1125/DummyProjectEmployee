package com.stackly.cloud.branch.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Component
@RequiredArgsConstructor
public class OrganizationLookup {

    private static final String EXISTS_SQL =
            "SELECT EXISTS (SELECT 1 FROM organizations WHERE id = ? AND is_deleted = false)";

    private static final String FIND_ID_BY_CODE_SQL =
            "SELECT id FROM organizations WHERE UPPER(code) = UPPER(?) AND is_deleted = false";

    private final JdbcTemplate jdbcTemplate;

    public boolean exists(UUID organizationId) {
        if (organizationId == null) {
            return false;
        }
        return Boolean.TRUE.equals(jdbcTemplate.queryForObject(EXISTS_SQL, Boolean.class, organizationId));
    }

    public Optional<UUID> findIdByCode(String code) {
        if (code == null || code.isBlank()) {
            return Optional.empty();
        }
        List<UUID> ids = jdbcTemplate.query(FIND_ID_BY_CODE_SQL,
                (rs, rowNum) -> rs.getObject("id", UUID.class), code.trim());
        return ids.stream().findFirst();
    }
}
