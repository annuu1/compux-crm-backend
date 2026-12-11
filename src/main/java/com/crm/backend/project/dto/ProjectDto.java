package com.crm.backend.project.dto;

import com.crm.backend.project.model.Project;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;

public record ProjectDto(
    @JsonProperty("project_id") UUID projectId,
        @JsonProperty("project_name") String projectName) {

    public static ProjectDto from(Project project) {
        return new ProjectDto(project.project_id(), project.project_name());
    }
}
