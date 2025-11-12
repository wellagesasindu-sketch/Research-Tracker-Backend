# Research Project Tracker - Spring Boot Backend

Implements the CMJD Research Project Tracker backend:

- Spring Boot 3, Java 17, Maven
- MySQL + Spring Data JPA
- Spring Security + JWT auth
- Role-based access: ADMIN, PI, MEMBER, VIEWER
- Entities: User, Project, Milestone, Document
- Clean layered architecture with services, DTOs, exception handling

## How to Run

1. Update `src/main/resources/application.properties` with your MySQL username/password and JWT secret.
2. Create DB (or let Hibernate auto-create):
   - `research_tracker`
3. Build & run:
   - `mvn clean install`
   - `mvn spring-boot:run`
4. Use Postman:
   - `POST /api/auth/signup`
   - `POST /api/auth/login` → get JWT
   - Use `Authorization: Bearer <token>` for secured endpoints.

