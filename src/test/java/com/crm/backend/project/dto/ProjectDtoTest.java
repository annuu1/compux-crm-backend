package com.crm.backend.project.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.crm.backend.project.model.Project;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class ProjectDtoTest {
    @Test
    void mapsProjectAndSerializesApiFieldNames() throws Exception {
        UUID projectId = UUID.fromString("3ddfe9f6-f397-11f1-baa5-408d5c6584d6");
        ProjectDto dto = ProjectDto.from(new Project(projectId, "Project Alpha"));

        assertEquals(
            "{\"project_id\":\"3ddfe9f6-f397-11f1-baa5-408d5c6584d6\",\"project_name\":\"Project Alpha\"}",
                new ObjectMapper().writeValueAsString(dto));
    }
}
