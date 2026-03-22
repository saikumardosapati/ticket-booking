# Ticket Master

A Spring Boot REST API for searching events, managing venues, content creators, and bookings built completely with Claude code.

## Running with Docker Compose (recommended)

Builds the app image and starts Elasticsearch in one command:

```bash
docker compose up --build
```

The app will be available at `http://localhost:8080` once Elasticsearch passes its health check.

```bash
docker compose down          # Stop and remove containers
docker compose down -v       # Also remove volumes
```

## Local Development (without Docker)

**Requirements:** Java 25, Gradle (wrapper included), Elasticsearch 8.x on `localhost:9200`

```bash
./gradlew build          # Compile and run tests
./gradlew compileJava    # Compile only
./gradlew test           # Run all tests
./gradlew bootRun        # Start the application (http://localhost:8080)
./gradlew clean          # Clean build artifacts
```

Run a single test class:
```bash
./gradlew test --tests "org.example.SomeTest"
```

## Tech Stack

| Layer       | Technology                                      |
|-------------|-------------------------------------------------|
| Language    | Java 25                                         |
| Framework   | Spring Boot 3.4.2                               |
| Build       | Gradle 9.2.0 (Kotlin DSL — `build.gradle.kts`) |
| Persistence | Spring Data JPA (Hibernate 6)                   |
| Database    | H2 in-memory (`jdbc:h2:mem:ticketmaster`)       |
| Search      | Elasticsearch 8.x via Spring Data Elasticsearch |
| Migrations  | Flyway (`src/main/resources/db/migration/`)     |
| Testing     | JUnit 5 via `spring-boot-starter-test`          |

H2 console is available at `/h2-console` while the app is running.

## API Reference

### Person CRUD

| Method   | Endpoint              | Description          | Body                  | Response |
|----------|-----------------------|----------------------|-----------------------|----------|
| `POST`   | `/api/persons`        | Create a person      | `PersonCreateRequest` | `201 Created` + `PersonResponse` |
| `GET`    | `/api/persons`        | List all persons     | —                     | `200 OK` + array |
| `GET`    | `/api/persons/{id}`   | Get person by ID     | —                     | `200 OK` + `PersonResponse` |
| `PUT`    | `/api/persons/{id}`   | Update person        | `PersonUpdateRequest` | `200 OK` + `PersonResponse` |
| `DELETE` | `/api/persons/{id}`   | Delete person        | —                     | `204 No Content` |

**Create person body** (`firstName`, `lastName`, `email` required; `email` must be unique):
```json
{
  "firstName": "Jane",
  "lastName": "Doe",
  "email": "jane.doe@example.com",
  "phone": "+1-555-0100"
}
```

---

### Venue CRUD

| Method   | Endpoint            | Description        | Body                | Response |
|----------|---------------------|--------------------|---------------------|----------|
| `POST`   | `/api/venues`       | Create a venue     | `VenueCreateRequest` | `201 Created` + `VenueResponse` |
| `GET`    | `/api/venues`       | List all venues    | —                   | `200 OK` + array |
| `GET`    | `/api/venues/{id}`  | Get venue by ID    | —                   | `200 OK` + `VenueResponse` |
| `PUT`    | `/api/venues/{id}`  | Update venue       | `VenueUpdateRequest` | `200 OK` + `VenueResponse` |
| `DELETE` | `/api/venues/{id}`  | Delete venue       | —                   | `204 No Content` |

**Create venue body** (`name` and `capacity` required):
```json
{
  "name": "The Grand Arena",
  "address": "123 Main St",
  "city": "New York",
  "capacity": 5000
}
```

---

### Content Creator CRUD

| Method   | Endpoint                        | Description               | Body                          | Response |
|----------|---------------------------------|---------------------------|-------------------------------|----------|
| `POST`   | `/api/content-creators`         | Add a content creator     | `ContentCreatorCreateRequest` | `201 Created` + `ContentCreatorResponse` |
| `GET`    | `/api/content-creators`         | List all creators         | —                             | `200 OK` + array |
| `GET`    | `/api/content-creators/{id}`    | Get creator by ID         | —                             | `200 OK` + `ContentCreatorResponse` |
| `PUT`    | `/api/content-creators/{id}`    | Update creator            | `ContentCreatorUpdateRequest` | `200 OK` + `ContentCreatorResponse` |
| `DELETE` | `/api/content-creators/{id}`    | Delete creator            | —                             | `204 No Content` |

**Create content creator body** (`name` required; all other fields optional):
```json
{
  "name": "Jane Doe",
  "bio": "Electronic music producer",
  "genre": "Electronic",
  "contentType": "MUSICIAN",
  "personId": 1
}
```

**Update content creator body** (all fields optional — only provided fields are updated):
```json
{
  "genre": "Techno",
  "contentType": "DJ"
}
```

---

### Event CRUD

| Method   | Endpoint            | Description                  | Body              | Response |
|----------|---------------------|------------------------------|-------------------|----------|
| `POST`   | `/api/events`       | Create a new event           | `EventCreateRequest` | `201 Created` + `EventResponse` |
| `GET`    | `/api/events/{id}`  | Get event by ID              | —                 | `200 OK` + `EventResponse` |
| `PUT`    | `/api/events/{id}`  | Update event (partial update)| `EventUpdateRequest` | `200 OK` + `EventResponse` |
| `DELETE` | `/api/events/{id}`  | Delete event                 | —                 | `204 No Content` |

**Create event body:**
```json
{
  "title": "Rock Night",
  "contentCreatorId": 1,
  "venueId": 2,
  "eventDate": "2025-06-15T20:00:00",
  "price": 49.99,
  "totalSeats": 500
}
```

**Update event body** (all fields optional — only provided fields are updated):
```json
{
  "title": "Rock Night — Extended",
  "price": 59.99,
  "status": "CANCELLED"
}
```

---

### Search Events

```
GET /api/events/search
```

Backed by Elasticsearch. All parameters are optional — omitting all returns every indexed event.

| Parameter     | Type   | Required | Description                                     |
|---------------|--------|----------|-------------------------------------------------|
| `creatorName` | string | No       | Full-text match on creator name                 |
| `startDate`   | date   | No       | ISO-8601 format: `yyyy-MM-dd`                   |
| `endDate`     | date   | No       | ISO-8601 format: `yyyy-MM-dd`                   |
| `cities`      | string | No       | Repeatable: `&cities=NYC&cities=Chicago`        |

**Example:**
```
GET /api/events/search?creatorName=john&startDate=2025-01-01&cities=NYC
```

> Events are automatically indexed in Elasticsearch on create/update and removed on delete.

## Database Schema

Managed by Flyway. Migration files are in `src/main/resources/db/migration/`:

| Migration                        | Description                                         |
|----------------------------------|-----------------------------------------------------|
| `V1__Create_schema.sql`          | Creates `content_creators`, `venues`, `events`, `bookings`, `booked_seats` |
| `V2__Add_city_to_venues.sql`     | Adds `city` column to `venues`                      |
| `V3__Add_persons_table.sql`      | Adds `persons` table; links `bookings` and `content_creators` to `persons`; adds `content_type` to `content_creators` |

Schema validation is enforced on startup (`spring.jpa.hibernate.ddl-auto=validate`).

## Further Reading

- [Project Description](docs/PROJECT_DESCRIPTION.md)
- [High-Level Flow & Architecture](docs/HIGH_LEVEL_FLOW.md)
- [Coding Standards](docs/CODING_STANDARDS.md)
