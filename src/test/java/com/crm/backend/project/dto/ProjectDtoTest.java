package com.crm.backend.project.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.crm.backend.project.model.Project;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

class ProjectDtoTest {
    @Test
    void mapsProjectAndSerializesApiFieldNames() throws Exception {
        ProjectDto dto = ProjectDto.from(new Project(12L, "Project Alpha"));

        assertEquals(
                "{\"project_id\":12,\"project_name\":\"Project Alpha\"}",
                new ObjectMapper().writeValueAsString(dto));
    }
}
