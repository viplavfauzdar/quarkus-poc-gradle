# Quarkus POC (Gradle)

Simple Quarkus REST CRUD service using:
- RESTEasy Reactive (JSON)
- Hibernate ORM with Panache
- PostgreSQL JDBC
- Flyway migrations
- JUnit 5 + RestAssured tests

## Prerequisites

- Java 17+
- Gradle 8+ (or run `gradle wrapper` to generate `./gradlew`)

## Run in dev mode

```bash
./gradlew quarkusDev
```

## Run tests

```bash
./gradlew test
```

## Build JVM runner

```bash
./gradlew build -Dquarkus.package.type=uber-jar
```

The runnable jar will be under `build/`.

## Docker build

```bash
./gradlew build -Dquarkus.package.type=uber-jar
docker build -f src/main/docker/Dockerfile.jvm -t quarkus-poc-gradle .
docker run --rm -p 8080:8080 \
  -e QUARKUS_DATASOURCE_JDBC_URL=jdbc:postgresql://host.docker.internal:5432/tododb \
  -e QUARKUS_DATASOURCE_USERNAME=todo \
  -e QUARKUS_DATASOURCE_PASSWORD=todo \
  quarkus-poc-gradle
```
