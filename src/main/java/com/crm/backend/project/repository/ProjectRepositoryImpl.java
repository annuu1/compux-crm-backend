
package com.crm.backend.project.repository;

import com.crm.backend.project.model.Project;
import java.util.List;
import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProjectRepositoryImpl implements ProjectRepository {

    private static final String FIND_ALL_SQL = """
            SELECT project_id, user_id, name, description, status, created_at, updated_at
            FROM projects
            ORDER BY name
            """;

    private static final String FIND_ALL_BY_USER_ID_SQL = """
            SELECT project_id, user_id, name, description, status, created_at, updated_at
            FROM projects
            WHERE user_id = ?
            ORDER BY name
            """;

    private static final String INSERT_PROJECT_SQL = """
            INSERT INTO projects (project_id, user_id, name, description, status)
            VALUES (?, ?, ?, ?, ?)
            """;

    private static final String FIND_PROJECT_BY_ID_SQL = """
            SELECT project_id, user_id, name, description, status, created_at, updated_at
            FROM projects
            WHERE project_id = ?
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
                resultSet.getString("user_id"),
                resultSet.getString("name"),
                resultSet.getString("description"),
                resultSet.getString("status"),
                resultSet.getTimestamp("created_at").toInstant(),
                resultSet.getTimestamp("updated_at").toInstant()
            )
        );
    }

    @Override
    public List<Project> getProjectsByUserId(Long userId) {
        return jdbcTemplate.query(FIND_ALL_BY_USER_ID_SQL, (resultSet, rowNumber) ->
            new Project(
                UUID.fromString(resultSet.getString("project_id")),
                resultSet.getString("user_id"),
                resultSet.getString("name"),
                resultSet.getString("description"),
                resultSet.getString("status"),
                resultSet.getTimestamp("created_at").toInstant(),
                resultSet.getTimestamp("updated_at").toInstant()
            )
        , userId.toString());
    }

    @Override
    public Project create(Long userId, Project project, String description, String status) {
        jdbcTemplate.update(INSERT_PROJECT_SQL,
                project.projectId().toString(),
                userId.toString(),
                project.projectName(),
                description,
                status);

        return jdbcTemplate.queryForObject(FIND_PROJECT_BY_ID_SQL, (resultSet, rowNumber) ->
                new Project(
                        UUID.fromString(resultSet.getString("project_id")),
                        resultSet.getString("user_id"),
                        resultSet.getString("name"),
                        resultSet.getString("description"),
                        resultSet.getString("status"),
                        resultSet.getTimestamp("created_at").toInstant(),
                        resultSet.getTimestamp("updated_at").toInstant()),
                project.projectId().toString());
    }
}
