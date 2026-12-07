# game-server-manager

[![CI](https://github.com/eSquire-qq/game-server-manager/actions/workflows/ci.yml/badge.svg)](https://github.com/eSquire-qq/game-server-manager/actions/workflows/ci.yml)

A REST service that creates, runs and backs up game servers in Docker containers.
The first supported game is Minecraft (the `itzg/minecraft-server` image).

> **Status:** early development. The project skeleton, local database and CI are in place;
> the features below are planned and are added stage by stage (see [Roadmap](#roadmap)).

## Tech stack

- Java 25, Spring Boot 4.2
- Spring Web MVC, Spring Data JPA, Bean Validation, Spring Boot Actuator
- PostgreSQL 18, Flyway
- Docker Compose for local development, Testcontainers for tests
- Maven (via the Maven Wrapper), GitHub Actions

## Getting started

### Requirements

- JDK 25
- Docker (Docker Desktop on Windows and macOS)

Maven does not need to be installed: the project uses the Maven Wrapper (`mvnw`).

### Configuration

Secrets are kept in a `.env` file, which is not committed. Create it from the template:

```bash
cp .env.example .env
```

Then set your own values in `.env`.

### Run

```bash
./mvnw spring-boot:run
```

On Windows use `.\mvnw.cmd` instead of `./mvnw`.

On startup, Spring Boot runs `compose.yaml` and starts PostgreSQL in Docker.
Connection details are passed to the application automatically, so `application.yaml`
contains no `spring.datasource.*` settings.

Check that the application is up:

```bash
curl http://localhost:8080/actuator/health
```

Expected response: `{"status":"UP"}`.

### Tests

```bash
./mvnw verify
```

Integration tests start their own PostgreSQL container with Testcontainers,
so Docker must be running. The same command runs in CI on every push and pull request to `main`.

## Roadmap

- [x] **0. Foundation:** Spring Boot skeleton, PostgreSQL in Docker Compose, CI
- [ ] **1. Game servers:** `GameServer` entity, CRUD API, Flyway migrations, Testcontainers tests
- [ ] **2. Containers:** `ContainerRuntime` interface with a `docker-java` implementation; start and stop a Minecraft server
- [ ] **3. Console:** server logs over WebSocket, commands over RCON
- [ ] **4. Security:** Spring Security, roles, audit log
- [ ] **5. Backups:** world backups to MinIO (S3-compatible storage)
- [ ] **6. Monitoring:** Prometheus metrics, Grafana dashboards, Telegram alerts
- [ ] **7. Deployment:** VPS with Nginx and HTTPS, provisioned with Ansible
- [ ] **8. UI:** web interface with Thymeleaf and htmx
