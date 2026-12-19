# Unified Transport Booking Application

A learning project with two independently deployable REST services:

- **Bus Booking API** — Java 8+ / Spring Boot 2.7.18 / MySQL
- **Train Booking API** — Python 3.12+ / Flask / PostgreSQL
- **Frontends** — plain HTML/CSS/JavaScript and a React/Vite application
- **API gateway / reverse proxy** — NGINX

This repository is deliberately organized for DevOps practice. It contains application source, tests, database initialization scripts, NGINX routing, and documentation. Dockerfiles and Docker Compose are intentionally omitted so they can be created during the Docker learning phase.

## Architecture

```text
Browser
  |-- Plain HTML/JS frontend or React frontend
  |
  v
NGINX API gateway
  |-- /api/bus/*   --> Java Bus Booking API (port 8081)
  |                    |--> MySQL
  |
  |-- /api/train/* --> Python Train Booking API (port 8082)
                       |--> PostgreSQL
```

The gateway removes the `/api/bus` and `/api/train` prefixes before forwarding requests. Both services expose `GET /health`.

## Repository layout

```text
frontend/
  html-css-javascript/
  react/
backend/
  bus-booking-java/
  train-booking-python/
api-gateway/nginx.conf
databases/mysql/init.sql
databases/postgresql/init.sql
documentation/
testing/
```

## API contract

### Bus service — `http://localhost:8081`

- `GET /health`
- `GET /api/buses`
- `POST /api/bookings`

Example request:

```json
{
  "customerName": "Asha",
  "source": "Vijayawada",
  "destination": "Hyderabad",
  "journeyDate": "2027-01-15",
  "seats": 2
}
```

### Train service — `http://localhost:8082`

- `GET /health`
- `GET /api/trains`
- `POST /api/bookings`

Example request:

```json
{
  "customerName": "Ravi",
  "source": "Nellore",
  "destination": "Chennai",
  "journeyDate": "2027-01-15",
  "seats": 1
}
```

Both booking endpoints return HTTP 201 on success and HTTP 400 for invalid input. Database persistence is enabled when the relevant database environment variables are configured. Without them, each service runs in demo/in-memory mode to make the first API exercises easier.

## Run locally

### 1. Java bus API

Requirements: JDK 8 or newer and Maven 3.6+.

```bash
cd backend/bus-booking-java
mvn test
mvn spring-boot:run
```

The API listens on port `8081`.

Optional MySQL settings:

```bash
export DB_URL='jdbc:mysql://localhost:3306/bus_booking'
export DB_USERNAME='bus_user'
export DB_PASSWORD='change_me'
mvn spring-boot:run
```

### 2. Python train API

Requirements: Python 3.12+.

```bash
cd backend/train-booking-python
python3 -m venv venv
source venv/bin/activate
python -m pip install -e '.[dev]'
python -m pytest -v
python -m train_booking
```

The API listens on port `8082`.

Optional PostgreSQL settings:

```bash
export DATABASE_URL='postgresql+psycopg://train_user:change_me@localhost:5432/train_booking'
python -m train_booking
```

### 3. Plain HTML frontend

Open `frontend/html-css-javascript/index.html` in a browser. By default it calls the gateway at `http://localhost:8080`. Change `API_BASE_URL` in `app.js` if needed.

### 4. React frontend

```bash
cd frontend/react
npm install
npm run dev
```

Vite prints the local development URL. Set `VITE_API_BASE_URL` if the gateway is not at `http://localhost:8080`.

### 5. NGINX gateway

Install NGINX, then use `api-gateway/nginx.conf` as the site configuration. Ensure the two backend services are running on the same host or update the upstream hostnames.

## Configuration

Never commit passwords, private keys, or production secrets. Use environment variables or a secret manager. Example environment variable names are documented in each backend's `.env.example`.

## Tests

- Java: `mvn test`
- Python: `python -m pytest -v`

The included tests focus on validation and service behavior. Database integration tests require a running database and configured connection URL.

## Learning sequence

1. Understand the source tree and API contracts.
2. Practise Git status, add, commit, branch, log, remote, and push.
3. Build and run each service manually.
4. Practise NGINX routing.
5. Create Dockerfiles and Compose files as a separate exercise.
6. Add Jenkins, quality scanning, artifact management, Kubernetes, Terraform, and monitoring.

## Current scope

This is a training baseline, not a production ticketing platform. It does not yet implement authentication, payment processing, seat inventory locking, refunds, or real operator schedules.

