CREATE DATABASE IF NOT EXISTS researchhub CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE researchhub;
-- Tables are created/updated automatically by Spring Data JPA on first run.
-- users: id, name, email, password_hash, created_at
-- papers: id, title, authors, publication_year, subject, keywords, description, file_path, external_url, owner_id, uploaded_at
