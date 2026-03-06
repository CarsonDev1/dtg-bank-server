# Digital Banking System

This is a comprehensive Internet Banking backend application built with Spring Boot, PostgreSQL, and Spring Security.

## 🚀 Technologies

- **Backend Framework**: Spring Boot 3.4
- **Language**: Java 17
- **Database**: PostgreSQL 16 (Docker)
- **Security**: Spring Security + JWT
- **ORM / Data Access**: Spring Data JPA / Hibernate
- **Realtime**: Spring WebSocket
- **Mappers**: MapStruct
- **API Documentation**: Swagger (SpringDoc OpenAPI)

## 📦 Project Setup (Week 1)

The backend has been bootstrapped with the following configuration:
- Containerized PostgreSQL database (`docker-compose.yml`)
- Base directory structure for Enterprise layer architecture
- Maven wrapper installed for building
- Global exception handling and API response wrapping
- Core dependencies added (`pom.xml`)

## 🛠️ How to run locally

1. **Start the database via Docker:**
   ```bash
   docker-compose up -d
   ```

2. **Build the project:**
   ```bash
   mvnw.cmd clean compile
   ```

3. **Run the application:**
   ```bash
   mvnw.cmd spring-boot:run
   ```

4. **Access Swagger UI:**
   Open `http://localhost:8080/swagger-ui.html` in your browser.
