# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Start PostgreSQL (required before running the app)
docker-compose up -d

# Build
./mvnw clean compile

# Run application
./mvnw spring-boot:run

# Run all tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=ClassName

# Package (skip tests)
./mvnw package -DskipTests
```

On Windows use `mvnw.cmd` instead of `./mvnw`.

Swagger UI: `http://localhost:8080/swagger-ui.html`
API docs: `http://localhost:8080/api-docs`

## Architecture

**Stack:** Spring Boot 3.4.3 · Java 17 · PostgreSQL 16 · Spring Security + JWT (jjwt 0.12.6) · Spring Data JPA · MapStruct · SpringDoc OpenAPI · Spring WebSocket · Spring Mail

**Package layout** (`com.digitalbanking`):
```
config/       Spring beans and configuration (@Configuration classes)
controller/   REST controllers — thin, delegate to services
service/      Business logic layer
repository/   Spring Data JPA repositories
entity/       JPA entities mapped to DB tables
dto/
  request/    Inbound request bodies (validated with Bean Validation)
  response/   Outbound response shapes
  mapper/     MapStruct interfaces for entity ↔ DTO conversion
security/     JWT logic and Spring Security filters
exception/    GlobalExceptionHandler + custom exception types
util/         Stateless utility helpers
```

**API response contract:** All endpoints return `ApiResponse<T>` (`dto/response/ApiResponse.java`). Use its static factories: `ApiResponse.success(data)`, `ApiResponse.created(data)`, `ApiResponse.error(status, message)`.

**Exception handling:** Throw `ResourceNotFoundException`, `BadRequestException`, or `DuplicateResourceException` from any layer — `GlobalExceptionHandler` catches them and maps to the correct HTTP status automatically.

**Security model:** Stateless JWT (no sessions). `SecurityConfig` permits `/api/auth/**` and Swagger paths; everything else requires a valid Bearer token. JWT secret and expiration are read from `application.yml` (`jwt.secret`, `jwt.expiration`).

**DTO mapping:** Use MapStruct mappers (in `dto/mapper/`). MapStruct processors are wired in `pom.xml` with Lombok binding. Mapper beans are Spring-managed (`defaultComponentModel=spring`).

**Database:** Hibernate `ddl-auto: update` — schema is managed by JPA, not migration scripts. DB credentials: `postgres/postgres`, database `digital_banking`, port `5432`.

**OTP delivery:** Spring Mail configured for Gmail SMTP. Credentials injected via env vars `MAIL_USERNAME` / `MAIL_PASSWORD`.

**Realtime:** Spring WebSocket dependency is present for push notifications after transfers.
