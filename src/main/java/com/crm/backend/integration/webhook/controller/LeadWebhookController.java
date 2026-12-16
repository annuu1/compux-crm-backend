package com.crm.backend.integration.webhook.controller;

import com.crm.backend.contact.model.Contact;
import com.crm.backend.contact.repository.ContactRepository;
import com.crm.backend.integration.webhook.dto.LeadWebhookRequest;
import com.crm.backend.common.response.ApiResponse;
import com.crm.backend.common.response.ApiStatus;
import io.swagger.v3.oas.annotations.Parameter;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    public LeadWebhookController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @PostMapping("/leads")
    public ResponseEntity<ApiResponse<Contact>> getLeads(
            @Parameter(description = "Project that owns this lead", required = true)
            @RequestHeader("X-Project-Id") UUID projectId,
            @Valid @RequestBody LeadWebhookRequest request) {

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

}