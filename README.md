# AirBnb - Hotel Booking Platform

A production-grade hotel booking backend built with **Java 17, Spring Boot 3, Spring Security**, featuring dynamic pricing, payment processing, and concurrency-safe booking workflows.

---

## Architecture

```text
Client App  --->  Spring Boot (API Layer)  --->  PostgreSQL (Database)
                         |
                         v
                   Stripe API (Payments)
```

**Key architectural patterns:**
- Layered architecture (Controller -> Service -> Repository)
- DTO pattern for request/response separation
- Global exception handling with custom error responses
- JWT-based stateless authentication

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3, Spring Security |
| Database | PostgreSQL |
| Auth | JWT (Access + Refresh tokens) |
| Payments | Stripe (Payment Intent + Webhooks) |
| API Docs | Swagger / OpenAPI 3.0 |
| Containerization | Docker |
| Build | Maven |

---

## Features

### Core Booking Flow
- Hotel search with filters (location, dates, guests, price range)
- Real-time room inventory and availability checking
- Booking initialization with guest management
- Payment processing via Stripe Payment Intents
- Booking confirmation via idempotent webhook handlers
- Cancellation with refund handling

### Dynamic Pricing Engine
- Real-time price computation based on:
  - Current occupancy levels
  - Booking urgency (how close to check-in date)
  - Holiday/seasonal multipliers
  - Surge pricing based on demand signals

### Concurrency and Data Integrity
- **Optimistic locking** on inventory to prevent overbooking race conditions
- Database-level isolation ensuring data consistency under concurrent writes
- Idempotent payment webhook processing (safe for retries)

### Authentication and Authorization
- JWT-based authentication (access + refresh token rotation)
- Role-based access control (Admin, Operator, Guest)
- Secure password handling with BCrypt

### Admin Operations
- Hotel CRUD management
- Room inventory management
- Booking reports and analytics
- Hotel activation/deactivation

---

## API Documentation

Full Swagger docs: [anshul1822.github.io/AirBnb/swagger](https://anshul1822.github.io/AirBnb/swagger)

### Key Endpoints

**Authentication:**
- `POST /auth/signup` - User registration
- `POST /auth/login` - Login (returns JWT)
- `POST /auth/refresh` - Refresh access token

**Hotels:**
- `GET /hotels/search` - Search hotels with filters
- `GET /hotels/{id}/info` - Hotel details

**Booking:**
- `POST /bookings/init` - Initialize booking
- `POST /bookings/{id}/payments` - Initiate payment
- `POST /bookings/{id}/cancel` - Cancel booking

**Admin:**
- `POST /admin/hotels` - Create hotel
- `PATCH /admin/inventory/rooms/{id}` - Update inventory

**Webhook:**
- `POST /webhook/payment` - Stripe payment capture

---

## System Design Decisions

### Why Optimistic Locking for Bookings?
- Hotel rooms have high read-to-write ratio (many searches, fewer bookings)
- Pessimistic locking would create unnecessary contention on search queries
- Optimistic locking via version annotation detects conflicts only during actual booking writes
- Failed transactions are retried gracefully with user-friendly conflict messages

### Why Stripe Webhooks (not synchronous confirmation)?
- Payment processing is inherently asynchronous (3D Secure, bank delays)
- Webhook-based confirmation is more reliable than polling
- Idempotency keys prevent duplicate charges on retry
- Decouples payment status from booking API response time

### Why JWT with Refresh Token Rotation?
- Short-lived access tokens (15 min) minimize damage from token theft
- Refresh tokens enable seamless UX without re-login
- Token rotation detects token reuse (potential theft indicator)

---

## Setup and Run

### Prerequisites
- Java 17+
- Maven 3.8+
- PostgreSQL 14+
- Docker (optional)

### Local Development
```bash
git clone https://github.com/anshul1822/AirBnb.git
cd AirBnb
# Update src/main/resources/application.properties with your PostgreSQL credentials
./mvnw spring-boot:run
# API at http://localhost:8080
# Swagger UI at http://localhost:8080/swagger-ui.html
```

### Docker
```bash
docker build -t airbnb-api .
docker run -p 8080:8080 airbnb-api
```

---

## Project Structure
```text
src/main/java/
  config/          - Security, Swagger, App config
  controller/      - REST controllers
  dto/             - Request/Response DTOs
  entity/          - JPA entities
  exception/       - Custom exceptions and global handler
  repository/      - Spring Data JPA repositories
  service/         - Business logic layer
  security/        - JWT filter, auth provider
```

---

## License
MIT
