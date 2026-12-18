# Quarkus Learning API

A small, practical **Quarkus 4** REST API project designed for developers coming from **Spring Boot**.

It demonstrates the Quarkus equivalents of familiar Spring concepts: REST controllers, DI, config, validation, JPA/Panache, health checks, OpenAPI/Swagger, tests, Docker, and native builds.

## Highlights

- **Quarkus 4** + **Java 21**
- REST API with **Quarkus REST (Jakarta REST)**
- CRUD example with **Hibernate ORM + Panache** (H2 in-memory DB)
- **Bean Validation** and JSON error responses
- **Typed config** with `@ConfigMapping`
- **SmallRye Health** endpoint (`/q/health`)
- **OpenAPI + Swagger UI**
- **Docker** (native image) + `docker-compose.yml`
- **Tests** with `@QuarkusTest` + REST Assured

## Spring Boot → Quarkus mapping

| Spring Boot | Quarkus (this project) |
|---|---|
| `@SpringBootApplication` | No main class needed (Quarkus bootstraps at build/runtime) |
| `@RestController` / `@RequestMapping` | `@Path` (JAX-RS resource) |
| `@GetMapping` / `@PostMapping` / ... | `@GET` / `@POST` / ... |
| `@Service` / `@Component` | CDI bean (`@ApplicationScoped`) |
| Constructor injection | Constructor injection (same style) |
| `@ConfigurationProperties` | `@ConfigMapping` |
| `spring-boot-starter-web` | `quarkus-rest` + `quarkus-rest-jackson` |
| `spring-boot-starter-validation` | `quarkus-hibernate-validator` |
| `spring-boot-starter-data-jpa` | `quarkus-hibernate-orm-panache` |
| Spring Data `JpaRepository` | Panache entity methods (`listAll`, `findByIdOptional`, `persist`, `deleteById`) |
| `@Transactional` | `jakarta.transaction.Transactional` |
| `@ControllerAdvice` | JAX-RS `ExceptionMapper` (`@Provider`) |
| Actuator health | SmallRye Health (`/q/health`) |
| springdoc-openapi / Swagger UI | `quarkus-smallrye-openapi` (`/q/openapi`, `/q/swagger-ui`) |
| `@SpringBootTest` | `@QuarkusTest` |

## Project structure

```text
.
├── docker-compose.yml
├── pom.xml
├── src/
│   ├── main/
│   │   ├── docker/
│   │   │   ├── Dockerfile.jvm
│   │   │   └── Dockerfile.native
│   │   ├── java/com/example/learning/
│   │   │   ├── greeting/          # simple endpoint + typed config
│   │   │   ├── health/            # readiness health check
│   │   │   └── todo/              # CRUD API (resource/service/entity/DTO/mappers)
│   │   └── resources/
│   │       └── application.properties
│   └── test/java/com/example/learning/
│       ├── greeting/
│       ├── health/
│       ├── openapi/
│       └── todo/
└── README.md
```

## Prerequisites

- **Java 21**
- **Docker** (optional, for container/native container build)
- Maven is **not required** (Maven Wrapper included)

## Quick start (dev mode)

Run the app with live reload:

```powershell
.\mvnw.cmd quarkus:dev
```

App URLs:

- API base: http://localhost:8080
- Swagger UI: http://localhost:8080/q/swagger-ui
- OpenAPI (YAML): http://localhost:8080/q/openapi
- OpenAPI (JSON): http://localhost:8080/q/openapi?format=json
- Health: http://localhost:8080/q/health
- Dev UI: http://localhost:8080/q/dev-ui

## API examples

### Greeting

```powershell
curl http://localhost:8080/hello
curl "http://localhost:8080/hello?name=SpringDeveloper"
```

### Todos (CRUD)

```powershell
# Create
curl -X POST http://localhost:8080/api/todos ^
  -H "Content-Type: application/json" ^
  -d "{\"title\":\"Learn Quarkus\",\"completed\":false}"

# List
curl http://localhost:8080/api/todos

# Get by id
curl http://localhost:8080/api/todos/1

# Update
curl -X PUT http://localhost:8080/api/todos/1 ^
  -H "Content-Type: application/json" ^
  -d "{\"title\":\"Learn Quarkus deeply\",\"completed\":true}"

# Delete
curl -X DELETE http://localhost:8080/api/todos/1
```

## Run tests

```powershell
.\mvnw.cmd test
```

## Build (JVM)

```powershell
.\mvnw.cmd package
java -jar target/quarkus-app/quarkus-run.jar
```

## Build a native executable

### Option 1: Local GraalVM/Mandrel (produces a Windows `.exe` on Windows)

```powershell
.\mvnw.cmd package -Dnative
.\target\quarkus-learning-1.0.0-SNAPSHOT-runner.exe
```

### Option 2: Container build (no local GraalVM required)

```powershell
.\mvnw.cmd package "-Dnative" "-Dquarkus.native.container-build=true"
```

> Note: a container build produces a **Linux** native binary (`target/*-runner`), which is ideal for Docker/Linux/WSL.

## Run with Docker (native)

This repo includes a native Docker setup that uses the prebuilt Linux native runner.

```powershell
# 1) Build the native Linux runner (container build)
.\mvnw.cmd clean package "-Dnative" "-Dquarkus.native.container-build=true"

# 2) Build and run the container
docker compose up -d --build
```

Then open:

- http://localhost:8080/hello
- http://localhost:8080/q/swagger-ui
- http://localhost:8080/q/health

Stop:

```powershell
docker compose down
```

## Configuration notes

- Main config: `src/main/resources/application.properties`
- Example typed config: `GreetingConfig` (`greeting.message`)
- Docker Compose overrides the greeting via `GREETING_MESSAGE` env var
- DB schema is auto-created for this demo (`drop-and-create`) using H2 in-memory

## Why Quarkus feels different (quick notes)

- **Build-time optimization**: more work happens at build time for faster startup and lower memory use.
- **Developer joy**: `quarkus:dev` gives fast feedback and live reload.
- **Native-friendly**: same app can run on JVM or as a native executable.
- **Standards-based**: Jakarta REST, CDI, JPA, Bean Validation, MicroProfile Health/OpenAPI.

## License

This project is licensed under the MIT License (see `LICENSE`).
