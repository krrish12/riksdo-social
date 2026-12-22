# Riksdo Social API

Spring Boot REST API for Riksdo Social.

## Requirements
- Java 21
- Maven 3.9+
- Docker (for local PostgreSQL)

## Run PostgreSQL
From the repository root:

```bash
docker compose up -d postgres
```

## Run API
From this directory:

```bash
mvn spring-boot:run
```

Health check: `http://localhost:8080/api/v1/health`

## Configuration
Set `DATABASE_URL`, `DATABASE_USERNAME`, and `DATABASE_PASSWORD` as environment variables outside source control. The checked-in fallback credentials are for local development only. Production must use managed secrets and TLS.
