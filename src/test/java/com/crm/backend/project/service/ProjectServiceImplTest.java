package com.crm.backend.project.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.crm.backend.project.dto.CreateProjectRequest;
import com.crm.backend.project.model.Project;
import com.crm.backend.project.repository.ProjectRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class ProjectServiceImplTest {

    @Test
    void createsProjectOwnedByAuthenticatedUser() {
        ProjectRepository repository = org.mockito.Mockito.mock(ProjectRepository.class);
        when(repository.create(anyLong(), any(Project.class), anyString(), anyString()))
            .thenAnswer(invocation -> invocation.getArgument(1));
        ProjectServiceImpl service = new ProjectServiceImpl(repository);
        Long userId = 4735L;
        CreateProjectRequest request = new CreateProjectRequest(
                "Project Alpha",
                "Description",
                "ACTIVE");

        service.createProject(userId, request);

        ArgumentCaptor<Project> projectCaptor = ArgumentCaptor.forClass(Project.class);
        verify(repository).create(
                org.mockito.ArgumentMatchers.eq(userId),
                projectCaptor.capture(),
                org.mockito.ArgumentMatchers.eq("Description"),
                org.mockito.ArgumentMatchers.eq("ACTIVE"));

        Project project = projectCaptor.getValue();
        assertNotNull(project.project_id());
        assertEquals("Project Alpha", project.project_name());
    }
}