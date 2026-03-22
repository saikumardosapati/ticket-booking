# Coding Standards

## Core Principles

| Principle       | Description                                                   |
|-----------------|---------------------------------------------------------------|
| **Readability** | Prioritize code clarity and maintainability over cleverness   |
| **Consistency** | Follow existing patterns already established in the codebase  |
| **Simplicity**  | Avoid unnecessary complexity; favor straightforward solutions |

## Java Standards

### Immutability
- Use `final` on fields, local variables, and method parameters wherever the value is not reassigned.
- Prefer Java records for DTOs — they are immutable by construction.

### Exception Handling
- Handle exceptions with `try-catch` only where recovery logic is meaningful.
- Propagate exceptions clearly when the caller is better placed to handle them.
- Use custom exception classes (in `exception/`) rather than raw `RuntimeException` for domain errors.
- Centralise HTTP error responses in `GlobalExceptionHandler` (`@RestControllerAdvice`).

### Layering Rules
- **Controllers** handle HTTP concerns only (parsing, status codes). No business logic.
- **Services** contain business logic. Always depend on the interface, never on the concrete implementation.
- **Repositories** are pure data-access. No business logic.
- **Specifications** are stateless, side-effect-free filter predicates.
- **Mappers** perform entity-to-DTO conversion only.

### Naming
- Classes: `PascalCase`
- Methods and variables: `camelCase`
- Constants: `UPPER_SNAKE_CASE`
- Database columns and table names: `snake_case` (mapped explicitly via `@Column(name = ...)` where the default would differ)

### Testing
- Write unit tests for service and specification logic.
- Use `@SpringBootTest` for integration tests that require the full application context.
- Test class names follow the pattern `<SubjectClass>Test`.
- Run a single test class: `./gradlew test --tests "org.example.SomeTest"`

## Database & Migrations

- All schema changes go through Flyway migration scripts in `src/main/resources/db/migration/`.
- Never alter existing migration files; always add a new versioned file (`V{n}__Description.sql`).
- `spring.jpa.hibernate.ddl-auto=validate` — Hibernate must match the Flyway-managed schema on startup.
- Use `@EntityGraph` on repository methods that load associated entities to prevent N+1 queries.
- Prefer path navigation in Specifications (`root.get("relation").get("field")`) over explicit joins to avoid conflicts with EntityGraph fetch joins.
