package com.crm.backend.project.service;

import com.crm.backend.project.dto.ProjectDto;
import com.crm.backend.project.dto.CreateProjectRequest;
import java.util.List;

public interface ProjectService {
    List<ProjectDto> getProjects();

    List<ProjectDto> getProjectsByUserId(Long userId);

    ProjectDto createProject(Long userId, CreateProjectRequest request);
}