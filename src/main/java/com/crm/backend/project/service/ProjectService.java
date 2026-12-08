package com.crm.backend.project.service;

import com.crm.backend.project.dto.ProjectDto;
import java.util.List;

public interface ProjectService {
    List<ProjectDto> getProjects();
}