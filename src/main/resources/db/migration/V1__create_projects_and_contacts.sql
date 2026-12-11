-- Flyway migration: V1__create_projects_and_contacts.sql
-- Database: MySQL 8.0+
-- MySQL does not have a native UUID column type, so UUIDs are stored as CHAR(36).
-- Generate project_id and contact_id in the application (or replace with a DB-side strategy).

CREATE TABLE projects (
    project_id  CHAR(36)     NOT NULL,
    user_id     CHAR(36)     NOT NULL,
    name        VARCHAR(255) NOT NULL,
    description TEXT         NULL,
    status      VARCHAR(50)  NULL,

    CONSTRAINT pk_projects PRIMARY KEY (project_id),
    INDEX idx_projects_user_id (user_id)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;

CREATE TABLE contacts (
    contact_id      CHAR(36)     NOT NULL,
    project_id      CHAR(36)     NOT NULL,
    full_name       VARCHAR(255) NOT NULL,
    email           VARCHAR(255) NULL,
    phone           VARCHAR(50)  NOT NULL,
    company_name    VARCHAR(255) NULL,
    designation     VARCHAR(255) NULL,
    lifecycle_stage VARCHAR(100) NULL,
    lead_source     VARCHAR(100) NULL,
    is_deleted      BOOLEAN      NOT NULL DEFAULT FALSE,
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
                                  ON UPDATE CURRENT_TIMESTAMP,
    custom_fields   JSON         NULL,

    CONSTRAINT pk_contacts PRIMARY KEY (contact_id),
    CONSTRAINT fk_contacts_project
        FOREIGN KEY (project_id)
        REFERENCES projects (project_id)
        ON DELETE CASCADE,

    INDEX idx_contacts_project_id (project_id),
    INDEX idx_contacts_phone (phone),
    INDEX idx_contacts_email (email)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;
