package com.crm.backend.integration.webhook.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadWebhookRequest {

    @NotBlank(message = "fullName is required")
    @Size(max = 100, message = "fullName must be at most 100 characters")
    private String fullName;

    @Email(message = "email must be a valid address")
    @Size(max = 255, message = "email must be at most 255 characters")
    private String email;              // optional

    @NotBlank(message = "phone is required")
    @Size(max = 50, message = "phone must be at most 50 characters")
    private String phone;              // optional

    @Size(max = 2000, message = "description must be at most 2000 characters")
    private String description;        // optional

    @NotNull(message = "projectId is required")
    private UUID projectId;
}