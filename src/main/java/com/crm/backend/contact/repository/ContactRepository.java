package com.crm.backend.contact.repository;

import com.crm.backend.contact.model.Contact;
import java.util.UUID;

public interface ContactRepository {
    boolean existsProject(UUID projectId);

    void insert(Contact contact);
}