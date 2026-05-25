# 🎟️ TicketXpress Backend

High-Traffic Ticket War Management System built with Java Spring Boot, Redis, RabbitMQ, PostgreSQL, and Docker.

---

# 📌 Overview

TicketXpress is an enterprise-scale backend system designed to handle extreme traffic spikes during concert ticket sales or flash sale events.

This project focuses on:

- High concurrency handling
- Distributed stock locking
- Queue-based asynchronous processing
- Database load reduction
- Secure and scalable architecture

The system prevents:

- Double booking
- Overselling tickets
- Database overload during traffic spikes
- Request flooding during ticket wars

---

# 🚀 Tech Stack

| Technology | Purpose |
|---|---|
| Java Spring Boot | Backend REST API |
| PostgreSQL | Relational Database |
| Redis | In-memory cache & distributed locking |
| RabbitMQ | Asynchronous message queue |
| Docker & Docker Compose | Containerization |
| Spring Security + JWT | Authentication & Authorization |
| Redisson | Distributed lock implementation |
| JPA / Hibernate | ORM |
| Lombok | Boilerplate reduction |

---

# 🏗️ System Architecture

```text
Client Request
      ↓
API Gateway / Rate Limiter (Redis)
      ↓
Distributed Lock & Stock Validation
      ↓
RabbitMQ Queue
      ↓
Worker Service
      ↓
PostgreSQL Database
      ↓
Payment Webhook
      ↓
E-Ticket Generation
```

---

# 🎯 Main Features

## 👤 User Features

- User Registration
- User Login with JWT
- Browse Events
- View Event Details
- Purchase Tickets
- Queue Waiting System
- Order History
- Payment Status Tracking

## 🛠️ Admin Features

- Event Management
- Ticket Category Management
- Ticket Stock Monitoring
- Sales Analytics
- Transaction Monitoring

## ⚙️ System Features

- Redis Distributed Lock
- Rate Limiting
- RabbitMQ Async Queue
- Prevent Overselling
- Queue-Based Processing
- Dockerized Deployment

---

# 📂 Project Structure

```bash
ticketxpress-backend/
│
├── src/main/java/com/ticketxpress
│   ├── config/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── entity/
│   ├── dto/
│   ├── security/
│   ├── consumer/
│   ├── producer/
│   └── exception/
│
├── src/main/resources
│   ├── application.yml
│   └── data.sql
│
├── docker-compose.yml
├── Dockerfile
├── pom.xml
└── README.md
```

---

# 🗄️ Database Design

## users

| Field | Type |
|---|---|
| id | BIGSERIAL |
| name | VARCHAR |
| email | VARCHAR |
| password | VARCHAR |

---

## events

| Field | Type |
|---|---|
| id | BIGSERIAL |
| title | VARCHAR |
| location | VARCHAR |
| start_time | TIMESTAMP |

---

## tickets

| Field | Type |
|---|---|
| id | BIGSERIAL |
| event_id | BIGINT |
| category_name | VARCHAR |
| price | NUMERIC |
| total_capacity | INTEGER |

---

## orders

| Field | Type |
|---|---|
| id | UUID |
| user_id | BIGINT |
| ticket_id | BIGINT |
| quantity | INTEGER |
| total_amount | NUMERIC |
| status | VARCHAR |
| created_at | TIMESTAMP |

---

# 🔐 Authentication

TicketXpress uses JWT Authentication.

## Authentication Flow

1. User login
2. Server validates credentials
3. JWT token generated
4. Client stores token
5. Token sent on every protected request

---

# ⚡ Redis Distributed Lock

Redis + Redisson are used to prevent race conditions during ticket purchase.

## Purchase Flow

```text
User Click Buy Ticket
        ↓
Acquire Redis Lock
        ↓
Check Stock in Redis
        ↓
Reduce Stock Atomically
        ↓
Push Order to RabbitMQ
        ↓
Release Lock
```

---

# 📨 RabbitMQ Queue System

RabbitMQ is used to reduce direct write pressure to PostgreSQL.

## Queue Processing

```text
Producer Service
      ↓
RabbitMQ Exchange
      ↓
Queue
      ↓
Consumer Worker
      ↓
Save Order to Database
```

---

# 🛠️ API Endpoints

## 🔑 Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register user |
| POST | `/api/auth/login` | Login user |

---

## 🎫 Events

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/events` | Get all events |
| GET | `/api/events/{id}` | Get event detail |

---

## 🛒 Orders

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders` | Purchase ticket |
| GET | `/api/orders/{id}` | Get order detail |
| GET | `/api/history` | Get user order history |

---

## 💳 Payment

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/payment/webhook` | Payment callback simulation |

---

# 🐳 Docker Setup

## Run with Docker Compose

```bash
docker-compose up --build
```

---

# ⚙️ Environment Variables

Create `.env`

```env
SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/ticketxpress
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres

REDIS_HOST=redis
REDIS_PORT=6379

RABBITMQ_HOST=rabbitmq
RABBITMQ_PORT=5672

JWT_SECRET=your-secret-key
```

---

# ▶️ Running Locally

## 1️⃣ Clone Repository

```bash
git clone https://github.com/yourusername/ticketxpress-backend.git
```

---

## 2️⃣ Navigate Project

```bash
cd ticketxpress-backend
```

---

## 3️⃣ Run Dependencies

Make sure these services are running:

- PostgreSQL
- Redis
- RabbitMQ

---

## 4️⃣ Run Spring Boot

```bash
./mvnw spring-boot:run
```

---

# 📈 Performance Goals

| Metric | Target |
|---|---|
| Request Per Second | ≥ 5000 RPS |
| Overselling | 0% |
| Database Write Reduction | ≥ 70% |
| Queue Processing Delay | < 2 seconds |

---

# 🧪 Testing

Recommended testing tools:

- Postman
- JMeter
- K6
- Swagger/OpenAPI

---

# 📊 Monitoring

Suggested monitoring stack:

- Prometheus
- Grafana
- Spring Boot Actuator

---

# 🔥 Future Improvements

- Real Payment Gateway Integration
- Seat Mapping System
- WebSocket Live Queue
- Microservices Architecture
- Kubernetes Deployment
- Multi-region Scaling

---

# 👨‍💻 Contributors

- Ibrahim Ahmad

---

# 📄 License

This project is for educational and portfolio purposes.
