# Macroflow

Macroflow is a fitness and nutrition tracking backend built with Spring Boot. It helps users log meals, track macros, monitor weight, and use AI to speed up food entry — all behind a JWT-secured REST API.

---

## Features

### Authentication & users
- Register, login, and refresh tokens (JWT + refresh token flow)
- View and update user profile (`/api/v1/users/me`)

### Food library
- Browse and search a shared food item library (paginated)
- Fuzzy search powered by PostgreSQL `pg_trgm`
- Admin-only endpoint to add new food items

### Meal logging
- Log meals with multiple food items
- Automatic macro calculation (calories, protein, carbs, fat, fiber)
- Fetch meals by date or by ID

### Weight tracking
- Log body weight with timestamp
- Fetch latest weight entry

### Dashboard
- Aggregated quick-view for today:
  - Daily macro totals vs nutrition goals
  - Latest weight and change since previous log
  - List of today's meals

### AI-assisted logging
- **Image parsing** — upload a nutrition label photo; OpenAI extracts food name and macros
- **Natural language** — describe a meal in plain text (e.g. *"150g chicken and 2 eggs"*); AI parses items and matches them against the food library

---

## Tech stack

| Layer | Technology |
|---|---|
| Runtime | Java 17 |
| Framework | Spring Boot 4 |
| Database | PostgreSQL |
| ORM | Spring Data JPA / Hibernate |
| Security | Spring Security + JWT |
| API docs | SpringDoc OpenAPI (Swagger UI) |
| AI | OpenAI API via `RestClient` |
| Build | Maven |
| Containerization | Docker (multi-stage build) |

---

## API overview

All protected routes require a Bearer token in the `Authorization` header.

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/auth/register` | Create account |
| `POST` | `/api/v1/auth/login` | Login |
| `POST` | `/api/v1/auth/refresh-token` | Refresh access token |
| `GET` | `/api/v1/users/me` | Current user profile |
| `PATCH` | `/api/v1/users/me` | Update profile |
| `GET` | `/api/v1/foods?search=&page=&size=` | Search food library |
| `GET` | `/api/v1/foods/{id}` | Food item by ID |
| `POST` | `/api/v1/foods` | Create food item (admin) |
| `POST` | `/api/v1/meals` | Log a meal |
| `GET` | `/api/v1/meals?date=` | Meals for a date |
| `GET` | `/api/v1/meals/{id}` | Meal by ID |
| `POST` | `/api/v1/weights` | Log weight |
| `GET` | `/api/v1/weights/latest` | Latest weight |
| `GET` | `/api/v1/dashboard` | Today's aggregated dashboard |
| `POST` | `/api/v1/ai/parse-food-item` | Parse nutrition label image |
| `POST` | `/api/v1/ai/create-meal-from-nlp` | Parse meal from text |

**Swagger UI:** `http://localhost:8080/swagger-ui/index.html`

---

## Getting started

### Prerequisites
- Java 17+
- PostgreSQL
- Maven (or use the included `./mvnw` wrapper)
- OpenAI API key (for AI features)

### 1. Database

Create a PostgreSQL database:

```sql
CREATE DATABASE macroflow;
```

Enable trigram search (required for fuzzy food search):

```sql
CREATE EXTENSION IF NOT EXISTS pg_trgm;
```

Optionally seed sample food data:

```bash
psql -U postgres -d macroflow -f seed_files/seed_food_items.sql
```

### 2. Configuration

Create `src/main/resources/application.properties` (this file is gitignored):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/macroflow
spring.datasource.username=postgres
spring.datasource.password=your_password

jwt.secret=your_base64_secret
jwt.access-token-expiration=900000
jwt.refresh-token-expiration=1209600000

openai.api-key=${OPENAI_API_KEY}
openai.model=gpt-4o

spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB
```

Set your OpenAI key as an environment variable before running:

```powershell
$env:OPENAI_API_KEY = "your-key-here"
```

### 3. Run locally

```bash
./mvnw spring-boot:run
```

The API starts on **http://localhost:8080**.

### 4. Run with Docker

```bash
docker build -t macroflow .
docker run --env-file .env -e SPRING_PROFILES_ACTIVE=prod -p 8080:8080 macroflow
```

Production config reads secrets from environment variables (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`, `OPENAI_API_KEY`).

---

## Running tests

Unit tests use JUnit 5 and Mockito — no Spring context or database required.

```bash
./mvnw test
```

Run a specific test class:

```bash
./mvnw test -Dtest=WeightServiceImplTest
```

---

## Project structure

```
src/main/java/com/fitness/macroflow/
├── controller/     # REST endpoints
├── service/        # Business logic
├── repository/     # JPA repositories
├── entity/         # Database entities
├── dto/            # Request/response objects
├── security/       # JWT filter & security config
├── exceptions/     # Global error handling
└── utils/          # Enums, helpers, config

src/test/java/      # Unit tests
seed_files/         # SQL seed scripts
Dockerfile          # Multi-stage Docker build
```

---

## License

This project is for personal/portfolio use. Add a license if you plan to open-source it.
