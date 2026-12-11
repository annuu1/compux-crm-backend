package com.crm.backend.contact.repository;

import com.crm.backend.contact.model.Contact;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ContactRepositoryImpl implements ContactRepository {
    private static final String EXISTS_PROJECT_SQL = "SELECT COUNT(*) FROM projects WHERE project_id = ?";
    private static final String INSERT_CONTACT_SQL = """
            INSERT INTO contacts (
                contact_id, project_id, full_name, email, phone, company_name,
                designation, lifecycle_stage, lead_source, is_deleted, custom_fields
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    public ContactRepositoryImpl(JdbcTemplate jdbcTemplate, ObjectMapper objectMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean existsProject(UUID projectId) {
        Integer count = jdbcTemplate.queryForObject(EXISTS_PROJECT_SQL, Integer.class, projectId.toString());
        return count != null && count > 0;
    }

    @Override
    public void insert(Contact contact) {
        try {
            String customFields = objectMapper.writeValueAsString(contact.getCustomFields());
            jdbcTemplate.update(INSERT_CONTACT_SQL,
                    contact.getContactId().toString(),
                    contact.getProjectId().toString(),
                    contact.getFullName(),
                    contact.getEmail(),
                    contact.getPhone(),
                    contact.getCompanyName(),
                    contact.getDesignation(),
                    contact.getLifecycleStage(),
                    contact.getLeadSource(),
                    contact.isDeleted(),
                    customFields);
        } catch (JacksonException exception) {
            throw new IllegalStateException("Could not serialize contact custom fields", exception);
        }
    }
}