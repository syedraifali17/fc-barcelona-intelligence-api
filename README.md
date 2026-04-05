# FC Barcelona Squad & Match Intelligence API

A production-grade REST API built with Spring Boot that manages FC Barcelona's squad, 
La Liga match data, player statistics, and league standings.

## Live Demo
[Swagger UI](https://fc-barcelona-intelligence-api-production.up.railway.app/swagger-ui.html)

## Tech Stack
- Java 17
- Spring Boot 4.0.5
- Spring Security + JWT Authentication
- Spring Data JPA + Hibernate
- PostgreSQL
- Docker Compose
- Swagger / OpenAPI 3.0
- Maven
- Lombok

## Features
- Full FC Barcelona squad management with real 2024/25 players
- La Liga match scheduling and result recording
- Automatic standings calculation from match results
- Top scorer leaderboard
- JWT-based authentication with role-based access control
- Public read access, ADMIN-only write access
- Real data seeded on startup — 20 La Liga teams, full Barça squad, 38 matchdays
- Interactive Swagger documentation

## Project Structure
```
src/main/java/com/barca/api/
├── controllers/        # REST endpoints
├── Services/           # Business logic
├── repositories/       # Database access
├── entities/           # JPA entities
├── dto/
│   ├── request/        # Incoming request DTOs
│   └── response/       # Outgoing response DTOs
├── exception/          # Global exception handling
├── security/           # JWT filter, config, utilities
└── seeder/             # Data seeding on startup
```

## API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/auth/register | Register new admin account |
| POST | /api/auth/login | Login and receive JWT token |

### Squad
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | /api/players | Get full Barcelona squad | Public |
| GET | /api/players/{id} | Get player by ID | Public |
| POST | /api/players | Add player to squad | ADMIN |

### Matches
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | /api/matches | Get all matches | Public |
| GET | /api/matches/{id} | Get match by ID | Public |
| POST | /api/matches | Schedule a match | ADMIN |

### Teams
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | /api/teams | Get all La Liga teams | Public |
| GET | /api/teams/{id} | Get team by ID | Public |
| POST | /api/teams | Create a team | ADMIN |

### Seasons & Matchdays
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | /api/seasons | Get all seasons | Public |
| GET | /api/matchdays | Get all matchdays | Public |
| POST | /api/seasons | Create a season | ADMIN |
| POST | /api/matchdays | Create a matchday | ADMIN |

### Goals
| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| GET | /api/goals | Get all goals | Public |
| POST | /api/goals | Record a goal | ADMIN |

## Running Locally

### Prerequisites
- Java 17+
- Docker

### Steps

1. Clone the repository
\```bash
git clone https://github.com/syedraifali17/fc-barcelona-intelligence-api.git
cd fc-barcelona-intelligence-api
\```

2. Start the database
\```bash
docker compose up -d
\```

3. Run the application
\```bash
./mvnw spring-boot:run
\```

4. Open Swagger UI
\```
http://localhost:8080/swagger-ui.html
\```

### Authentication
Register an admin account:
\```json
POST /api/auth/register
{
  "username": "admin",
  "password": "yourpassword"
}
\```

Copy the token from the response, click **Authorize** in Swagger UI and paste it.

## Data Seeding
On first startup the application automatically seeds:
- 1 season (2024/25)
- 20 La Liga teams
- Full FC Barcelona first team squad with real shirt numbers and positions
- 38 matchdays

## Entity Relationships
```
Season → Matchday → Match → Goal → Player
Team → Player
Team → Match (home/away)
```
