package com.crm.backend.project.controller;

import com.crm.backend.project.dto.ProjectDto;
import com.crm.backend.project.service.ProjectService;
import java.util.List;

import com.crm.backend.common.response.ApiResponse;
import com.crm.backend.common.response.ApiStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/v1/projects")
@CrossOrigin(origins = "*")
public class ProjectController {
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProjectDto>>> getAllProjects() {
        var projects = projectService.getProjects();
        ApiStatus status = new ApiStatus(
            true,
            1,
            "Project Details REtrieved Successfully"
        );
        ApiResponse<List<ProjectDto>> response = new ApiResponse<>(
            status,
            projects
        );
        
        return ResponseEntity.ok(response);
    }
}