
package com.crm.backend.project.repository;

import com.crm.backend.project.model.Project;
import java.util.List;
import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProjectRepositoryImpl implements ProjectRepository {

    private static final String FIND_ALL_SQL = """
            SELECT project_id, name AS project_name
            FROM projects
            ORDER BY project_name
            """;

    private final JdbcTemplate jdbcTemplate;

    public ProjectRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Project> findAll() {
        return jdbcTemplate.query(FIND_ALL_SQL, (resultSet, rowNumber) ->
            new Project(
                UUID.fromString(resultSet.getString("project_id")),
                resultSet.getString("project_name")
            )
        );
    }
}
