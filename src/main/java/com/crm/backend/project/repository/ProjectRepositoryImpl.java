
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

    private static final String FIND_ALL_BY_USER_ID_SQL = """
            SELECT project_id, name AS project_name
            FROM projects
            WHERE user_id = ?
            ORDER BY name
            """;

        private static final String INSERT_PROJECT_SQL = """
            INSERT INTO projects (project_id, user_id, name, description, status)
            VALUES (?, ?, ?, ?, ?)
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

    @Override
    public List<Project> getProjectsByUserId(Long userId) {
        return jdbcTemplate.query(FIND_ALL_BY_USER_ID_SQL, (resultSet, rowNumber) ->
            new Project(
                UUID.fromString(resultSet.getString("project_id")),
                resultSet.getString("project_name")
            )
        , userId.toString());
    }

    @Override
    public Project create(Long userId, Project project, String description, String status) {
        jdbcTemplate.update(INSERT_PROJECT_SQL,
                project.project_id().toString(),
                userId.toString(),
                project.project_name(),
                description,
                status);
        return project;
    }
}
