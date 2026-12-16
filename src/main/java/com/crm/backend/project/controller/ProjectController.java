package com.crm.backend.project.controller;

import com.crm.backend.project.dto.ProjectDto;
import com.crm.backend.project.dto.CreateProjectRequest;
import com.crm.backend.project.service.ProjectService;
import java.util.List;

import com.crm.backend.common.response.ApiResponse;
import com.crm.backend.common.response.ApiStatus;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/projects")
@SecurityRequirement(name = "bearerAuth")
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
            "Project Details Retrieved Successfully"
        );
        ApiResponse<List<ProjectDto>> response = new ApiResponse<>(
            status,
            projects
        );
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<List<ProjectDto>>> getProjectsByUser(
            @AuthenticationPrincipal Long userId) {
        var projects = projectService.getProjectsByUserId(userId);
        ApiStatus status = new ApiStatus(
            true,
            1,
            "Project Details Retrieved Successfully"
        );
        ApiResponse<List<ProjectDto>> response = new ApiResponse<>(
            status,
            projects
        ); 
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProjectDto>> createProject(
            @AuthenticationPrincipal Long userId,
            @Valid @RequestBody CreateProjectRequest request) {
        ProjectDto project = projectService.createProject(userId, request);
        ApiStatus status = new ApiStatus(true, 1, "Project Created Successfully");
        ApiResponse<ProjectDto> response = new ApiResponse<>(status, project);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
}