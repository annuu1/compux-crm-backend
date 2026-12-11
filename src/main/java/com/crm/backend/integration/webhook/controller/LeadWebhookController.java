package com.crm.backend.integration.webhook.controller;

import com.crm.backend.contact.model.Contact;
import com.crm.backend.contact.repository.ContactRepository;
import com.crm.backend.integration.webhook.dto.LeadWebhookRequest;
import com.crm.backend.common.response.ApiResponse;
import com.crm.backend.common.response.ApiStatus;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("api/v1/webhook")
public class LeadWebhookController{

    private static final Logger logger = LoggerFactory.getLogger(LeadWebhookController.class);

    private final ContactRepository contactRepository;
    private final String defaultProjectId;

    public LeadWebhookController(
            ContactRepository contactRepository,
            @Value("${lead-webhook.default-project-id:}") String defaultProjectId) {
        this.contactRepository = contactRepository;
        this.defaultProjectId = defaultProjectId;
    }

    @PostMapping("/leads")
    public ResponseEntity<ApiResponse<Contact>> getLeads(@Valid @RequestBody LeadWebhookRequest request) {

        UUID projectId = resolveProjectId(request.getProjectId());
        if (!contactRepository.existsProject(projectId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown projectId: " + projectId);
        }

        Map<String, Object> customFields = new HashMap<>();
        if (request.getDescription() != null) {
            customFields.put("description", request.getDescription());
        }

        Instant now = Instant.now();
        Contact contact = Contact.builder()
                .contactId(UUID.randomUUID())
                .projectId(projectId)
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .leadSource("webhook")
                .createdAt(now)
                .updatedAt(now)
                .customFields(customFields)
                .build();

        contactRepository.insert(contact);

        logger.info("Received lead webhook: fullName={}, email={}, phone={}",
                    request.getFullName(), request.getEmail(), request.getPhone());

        ApiStatus status = new ApiStatus(
            true,
            1,
            "Lead Contact Created Successfully"
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(status, contact));
    }

    private UUID resolveProjectId(UUID requestProjectId) {
        if (requestProjectId != null) {
            return requestProjectId;
        }
        if (!StringUtils.hasText(defaultProjectId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "projectId is required unless lead-webhook.default-project-id is configured");
        }
        try {
            return UUID.fromString(defaultProjectId);
        } catch (IllegalArgumentException exception) {
            throw new IllegalStateException("lead-webhook.default-project-id must be a UUID", exception);
        }
    }
}