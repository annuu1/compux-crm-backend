package com.crm.backend.project.service;

import com.crm.backend.project.dto.ProjectDto;
import com.crm.backend.project.dto.CreateProjectRequest;
import com.crm.backend.project.model.Project;
import com.crm.backend.project.repository.ProjectRepository;
import java.util.List;
import java.util.UUID;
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

    @Override
    public List<ProjectDto> getProjectsByUserId(Long userId) {
        return projectRepository.getProjectsByUserId(userId).stream()
                .map(ProjectDto::from)
                .toList();
    }

    @Override
    public ProjectDto createProject(Long userId, CreateProjectRequest request) {
        Project project = new Project(
                UUID.randomUUID(),
                userId.toString(),
                request.projectName(),
                request.description(),
                request.status(),
                null,
                null);
        return ProjectDto.from(projectRepository.create(
                userId,
                project,
                request.description(),
                request.status()));
    }
}
