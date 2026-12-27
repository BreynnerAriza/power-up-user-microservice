<br />
<div align="center">
<h3 align="center">PRAGMA POWER-UP — User Microservice</h3>
  <p align="center">
    Backend microservice responsible for user management, roles, and authentication for the Food Court platform, built with Hexagonal Architecture.
  </p>
</div>

### Built With

* ![Java](https://img.shields.io/badge/Java_17-%23ED8B00.svg?style=for-the-badge&logo=java&logoColor=white)
* ![Spring Boot](https://img.shields.io/badge/Spring_Boot_3.2.5-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
* ![Gradle](https://img.shields.io/badge/Gradle-02303A.svg?style=for-the-badge&logo=Gradle&logoColor=white)
* ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
* ![Flyway](https://img.shields.io/badge/Flyway-CC0200?style=for-the-badge&logo=flyway&logoColor=white)

## Architecture

This service follows **Hexagonal Architecture (Ports & Adapters)** with mirror test packages under `src/test/java`:

```text
src/main/java/com/pragma/powerup
├── application      # DTOs, handlers, MapStruct mappers, OpenAPI schema constants
├── domain           # Models, constants, exceptions, API/SPI ports, use cases, validators
└── infrastructure   # REST controllers, exception handler, security, JPA adapters/entities/repositories, config
```

## Getting Started

### Prerequisites

* JDK 17+ [https://jdk.java.net/17/](https://jdk.java.net/17/)
* PostgreSQL [https://www.postgresql.org/download/](https://www.postgresql.org/download/)

### Recommended Tools

* IntelliJ IDEA Community [https://www.jetbrains.com/idea/download/](https://www.jetbrains.com/idea/download/)
* Postman [https://www.postman.com/downloads/](https://www.postman.com/downloads/)

### Installation

1. Clone the repository and enter the project directory:
   ```powershell
   cd power-up-user-microservice
   ```
2. Create an empty PostgreSQL database (`db_user`). You do **not** need to create tables or insert seed data manually — Flyway runs migrations automatically on startup (`src/main/resources/db/migration`) to create `roles` and `users` and seed `ROLE_OWNER`, while Hibernate validates the schema (`ddl-auto: validate`).
3. Create a local `.env` file in the project root from `.env.example` (never commit `.env`):
   ```powershell
   Copy-Item .env.example .env
   ```
   Then set your local database credentials:
   ```properties
   DB_URL=jdbc:postgresql://localhost:5432/db_user
   DB_USERNAME=your_db_username
   DB_PASSWORD=your_db_password
   ```
   Spring Boot loads `.env` automatically via `spring.config.import: optional:file:.env[.properties]`. In production or CI, provide `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` as environment variables.

## Usage

1. Run `UserMicroserviceApplication` from your IDE or with Gradle:
   ```powershell
   .\gradlew.bat bootRun
   ```
2. Open Swagger UI at [http://localhost:8081/swagger-ui/index.html](http://localhost:8081/swagger-ui/index.html).

### Database Migrations (Flyway)

Migrations live in `src/main/resources/db/migration` and run automatically when the application starts:

* `V1__create_roles_and_users_tables.sql`: creates `roles` and `users` tables with their constraints.
* `V2__seed_owner_role.sql`: inserts the initial `ROLE_OWNER` role (`ON CONFLICT DO NOTHING`).

To evolve the schema in future stories, add a new versioned file following the `V<number>__<description>.sql` convention rather than editing already-applied migrations. For pre-existing databases without `flyway_schema_history`, `baseline-on-migrate` is enabled at version `0` so the initial scripts execute idempotently.

## Tests & Coverage

Tests use JUnit 5, Mockito, and MockMvc (`@WebMvcTest`), with JaCoCo reporting and a minimum **80% line coverage** check wired to `check`.

* Run all tests and generate the JaCoCo report:
  ```powershell
  .\gradlew.bat test
  ```
* Run all tests and enforce the minimum coverage threshold:
  ```powershell
  .\gradlew.bat check
  ```
* Open the HTML coverage report at `build/reports/jacoco/test/html/index.html`.

### Current Test Suite (HU-01)

* **Domain:** `UserValidatorTest`, `UserUseCaseTest`, `InvalidDataExceptionTest`
* **Application:** `UserHandlerTest`
* **Infrastructure:** `RoleJpaAdapterTest`, `UserJpaAdapterTest`, `BcryptPasswordEncoderAdapterTest`, `UserRestControllerTest`, `ControllerAdvisorTest`
