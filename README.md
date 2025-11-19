# My Tracking Application

## Features

- REST API to record telemetry data (`POST /api/v1/telemetry`)  
- REST API to list latest device statuses (`GET /api/v1/devices/latest`)  
- Stores telemetry in PostgreSQL  
- Publishes events to Kafka (or Redis, configurable)  
- Maintains projection of latest measurements per device  

---

## Requirements

- Java 21  
- Maven 3.8+  
- Docker (for PostgreSQL and Kafka)  

---

## Running the Application

1. **Start PostgreSQL and Kafka using Docker Compose**

```bash
docker compose up -d
