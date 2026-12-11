package com.crm.backend.contact.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Contact {

    private UUID contactId;
    private UUID projectId;
    private String fullName;
    private String email;
    private String phone;
    private String companyName;
    private String designation;
    private String lifecycleStage;
    private String leadSource;

    @Builder.Default
    private boolean deleted = false;

    private Instant createdAt;
    private Instant updatedAt;

    @Builder.Default
    private Map<String, Object> customFields = new HashMap<>();
}