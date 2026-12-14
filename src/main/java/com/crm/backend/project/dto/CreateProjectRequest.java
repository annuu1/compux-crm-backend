package com.crm.backend.project.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateProjectRequest(
        @JsonProperty("project_name")
        @NotBlank(message = "project_name is required")
        @Size(max = 255, message = "project_name must be at most 255 characters")
        String projectName,
        String description,
        @Size(max = 50, message = "status must be at most 50 characters")
        String status) {
}