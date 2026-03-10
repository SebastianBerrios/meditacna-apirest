# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Run the application
./mvnw spring-boot:run

# Build (skip tests)
./mvnw clean package -DskipTests

# Run all tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=ClassName

# Compile only
./mvnw compile
```

## Tech Stack

- **Spring Boot 4.0.3** with Java 25
- **Spring Data JPA** + MySQL (`meditacna` database on localhost:3306)
- **Flyway** for DB migrations (files in `src/main/resources/db/migration/`)
- **Lombok** for boilerplate reduction
- **Bean Validation** (`@Valid`, `@NotBlank`, `@NotNull`, etc.)

## Architecture

Layered REST API with no service layer currently — controllers call repositories directly.

```
controller/     → REST endpoints (@RestController)
doctor/         → Doctor entity, DoctorRepository (JpaRepository), Speciality enum, DTOs
patient/        → Patient DTOs (no entity/repository yet — stub implementation)
address/        → Address @Embeddable class + DataAddress DTO
gender/         → Gender enum (MALE, FEMALE)
config/         → CORS config (allows localhost:3000)
```

DTOs use Java records. Entities use Lombok (`@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`).

## API Endpoints

| Method | Path       | Status           |
|--------|------------|------------------|
| GET    | /hello     | Health check     |
| POST   | /doctors   | Fully implemented with validation |
| POST   | /patients  | Stub (prints to console only)     |

## Database

Requires MySQL running locally with a `meditacna` database. Credentials are hardcoded in `application.properties`. Flyway runs migrations automatically on startup. `spring.jpa.hibernate.ddl-auto=update` is also active.

Migration naming convention: `V{version}__{description}.sql`

## Enums

`Speciality`: `GYNECOLOGY`, `PEDIATRICS`
`Gender`: `MALE`, `FEMALE`
