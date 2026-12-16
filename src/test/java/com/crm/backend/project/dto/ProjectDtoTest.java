package com.crm.backend.project.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.crm.backend.project.model.Project;
import tools.jackson.databind.ObjectMapper;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class ProjectDtoTest {
    @Test
    void mapsProjectAndSerializesApiFieldNames() throws Exception {
        UUID projectId = UUID.fromString("3ddfe9f6-f397-11f1-baa5-408d5c6584d6");
        Instant now = Instant.parse("2026-12-16T10:00:00Z");
        Project project = new Project(
                projectId,
                "4735",
                "Project Alpha",
                "Description",
                "ACTIVE",
                now,
                now);
        ProjectDto dto = ProjectDto.from(project);

        assertEquals(
                "{\"project_id\":\"3ddfe9f6-f397-11f1-baa5-408d5c6584d6\",\"user_id\":\"4735\",\"project_name\":\"Project Alpha\",\"description\":\"Description\",\"status\":\"ACTIVE\",\"created_at\":\"2026-12-16T10:00:00Z\",\"updated_at\":\"2026-12-16T10:00:00Z\"}",
                new ObjectMapper().writeValueAsString(dto));
    }
}
