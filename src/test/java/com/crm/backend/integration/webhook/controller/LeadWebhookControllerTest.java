package com.crm.backend.integration.webhook.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.crm.backend.contact.model.Contact;
import com.crm.backend.contact.repository.ContactRepository;
import com.crm.backend.integration.webhook.dto.LeadWebhookRequest;
import jakarta.validation.Validation;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.http.HttpStatus;

class LeadWebhookControllerTest {

    @Test
    void savesLeadAsContact() {
        ContactRepository repository = org.mockito.Mockito.mock(ContactRepository.class);
        UUID projectId = UUID.randomUUID();
        when(repository.existsProject(projectId)).thenReturn(true);
        LeadWebhookController controller = new LeadWebhookController(repository);
        LeadWebhookRequest request = LeadWebhookRequest.builder()
                .fullName("Jordan Lee")
                .email("jordan@example.com")
                .phone("555-0100")
                .description("Requested a product demo")
                .projectId(projectId)
                .build();

        var response = controller.getLeads(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Jordan Lee", response.getBody().getData().getFullName());
        assertEquals("jordan@example.com", response.getBody().getData().getEmail());
        assertEquals("555-0100", response.getBody().getData().getPhone());
        assertEquals("Requested a product demo",
                response.getBody().getData().getCustomFields().get("description"));

        ArgumentCaptor<Contact> contactCaptor = ArgumentCaptor.forClass(Contact.class);
        verify(repository).insert(contactCaptor.capture());
        assertEquals(projectId, contactCaptor.getValue().getProjectId());
        assertEquals("webhook", contactCaptor.getValue().getLeadSource());
    }

    @Test
    void requiresProjectIdInPayload() {
        LeadWebhookRequest request = LeadWebhookRequest.builder()
                .fullName("Jordan Lee")
                .phone("555-0100")
                .build();

        try (var validatorFactory = Validation.buildDefaultValidatorFactory()) {
            var violations = validatorFactory.getValidator().validate(request);
            assertEquals(1, violations.size());
            assertEquals("projectId", violations.iterator().next().getPropertyPath().toString());
        }
    }
}