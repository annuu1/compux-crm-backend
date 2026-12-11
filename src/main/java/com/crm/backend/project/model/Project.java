package com.crm.backend.project.model;

import java.util.UUID;

public record Project(
        UUID project_id,
        String project_name) {
}
