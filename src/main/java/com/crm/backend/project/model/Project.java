package com.crm.backend.project.model;

import java.time.Instant;
import java.util.UUID;

public record Project(
        UUID projectId,
        String userId,
        String projectName,
        String description,
        String status,
        Instant createdAt,
        Instant updatedAt) {
}
