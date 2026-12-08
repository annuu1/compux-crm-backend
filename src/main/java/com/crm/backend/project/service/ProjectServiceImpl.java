package com.crm.backend.project.service;

import com.crm.backend.project.dto.ProjectDto;
import com.crm.backend.project.repository.ProjectRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public List<ProjectDto> getProjects() {
        return projectRepository.findAll().stream()
                .map(ProjectDto::from)
                .toList();
    }
}
