# performance-monitor

Monitor execution times for batch processes and expose aggregated performance metrics over HTTP.

## Tech Stack

![Java 21](https://img.shields.io/badge/Java-21-007396?logo=java)
![Spring Boot 3](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?logo=spring-boot)
![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?logo=apache-maven)
![Lombok](https://img.shields.io/badge/Lombok-enabled-orange)
![Docker](https://img.shields.io/badge/Docker-compose-2496ED?logo=docker)

## Overview

This service ingests batch execution entries (simulated via a CSV file) and calculates key metrics:

- average
- min / max
- p95
- p99

It exposes a single endpoint that returns a summary computed from `src/main/resources/sample_data.csv`.

## Project Structure

```
performance-monitor/
├── src/main/java/com/luchotxrres/monitor/
│   ├── PerformanceMonitorApplication.java
│   ├── controller/MonitorController.java
│   ├── model/{BatchExecution, MetricsSummary}.java
│   └── service/BatchMonitorService.java
├── src/main/resources/sample_data.csv
├── src/test/java/com/luchotxrres/monitor/service/BatchMonitorServiceTest.java
├── docker-compose.yml
└── pom.xml
```

## API

- GET `/api/v1/monitor/summary` → returns metrics summary JSON

### Example Response

```json
{
  "count": 10,
  "averageMs": 3500.0,
  "minMs": 1000,
  "maxMs": 8000,
  "p95Ms": 8000,
  "p99Ms": 8000
}
```

Note: Values depend on the contents of `sample_data.csv`.

## How to Run

### With Maven (local JDK 21 required)

```bash
mvn -q -DskipTests spring-boot:run
```

Endpoint: `http://localhost:8080/api/v1/monitor/summary`

### With Docker Compose (no local JDK needed)

```bash
docker compose up --build
```

Endpoint: `http://localhost:8080/api/v1/monitor/summary`

## Testing

```bash
mvn test
```


