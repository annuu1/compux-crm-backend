package com.crm.backend.project.repository;

import com.crm.backend.project.model.Project;
import java.util.List;

public interface ProjectRepository {
    List<Project> findAll();
    List<Project> getProjectsByUserId(Long userId);
    Project create(Long userId, Project project, String description, String status);
}
