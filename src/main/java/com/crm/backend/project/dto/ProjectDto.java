package com.crm.backend.project.dto;

import com.crm.backend.project.model.Project;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.UUID;

public record ProjectDto(
        @JsonProperty("project_id") UUID projectId,
        @JsonProperty("user_id") String userId,
        @JsonProperty("project_name") String projectName,
        String description,
        String status,
        @JsonProperty("created_at") Instant createdAt,
        @JsonProperty("updated_at") Instant updatedAt) {

    public static ProjectDto from(Project project) {
        return new ProjectDto(
                project.projectId(),
                project.userId(),
                project.projectName(),
                project.description(),
                project.status(),
                project.createdAt(),
                project.updatedAt());
    }
}
