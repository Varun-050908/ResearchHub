# ResearchHub – Smart Research Paper Management Platform

A Java 17 + Spring Boot + MySQL web application for uploading, organizing, searching and accessing research-paper PDFs. The interface uses Thymeleaf, HTML and CSS. Academic discovery queries Europe PMC and OpenAlex.

## Features
- User registration and login (passwords stored as BCrypt hashes)
- Personal paper library backed by MySQL
- PDF upload (20 MB limit), view, download and delete
- Search your own papers by title, author, subject, keywords or description
- External academic discovery through Europe PMC and OpenAlex
- Responsive dashboard interface

## Requirements
- JDK 17 or later
- Maven 3.8+
- MySQL 8+

## Setup
1. Start MySQL Server.
2. Create the database (optional; the JDBC URL also creates it if the MySQL user has permission):
   ```sql
   CREATE DATABASE researchhub;
   ```
3. Open this folder in VS Code or IntelliJ.
4. Configure the database credentials. The defaults are `root` with an empty password. For a different setup, set environment variables:
   - `DB_URL` (default `jdbc:mysql://localhost:3306/researchhub?...`)
   - `DB_USERNAME`
   - `DB_PASSWORD`
5. Run:
   ```bash
   mvn spring-boot:run
   ```
6. Open http://localhost:8080 and create an account.

## VS Code
Install the Extension Pack for Java and Spring Boot Extension Pack, open the project folder, wait for Maven import, then run `ResearchHubApplication.java` or use the terminal command above.

## Storage and database
- MySQL stores user accounts and paper metadata. JPA creates/updates the tables on startup (`spring.jpa.hibernate.ddl-auto=update`).
- Uploaded PDFs are stored in the local `uploads/` directory. Back up this directory together with the database.
- The first account is created through the registration page; there is no hard-coded demo password.

## Notes
- External academic APIs require an internet connection. If a provider is unavailable, external results may be empty; your local library still works.
- This is an academic/demo starter project. Before public deployment, add production-grade authorization/security controls, CSRF protection, rate limiting, file-content inspection, HTTPS, and managed file storage. Keep database credentials out of source control.
