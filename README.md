# 🏆 Sports Tournament Management System (Microservices)

A backend microservices-based Sports Tournament Management System built using **Spring Boot** and **Spring Cloud**. The application enables authentication, tournament management, team management, tournament registrations, and AI-powered reminder generation.

The project follows a distributed microservices architecture using **API Gateway**, **Eureka Service Discovery**, **JWT Authentication**, **OpenFeign**, **Resilience4j Circuit Breaker**, and **Spring AI**.

---

# 🚀 Features

### Authentication Service
- User Registration
- User Login
- JWT Authentication
- Role-Based Authorization (ORGANIZER, PLAYER)
- BCrypt Password Encryption
- Stateless Authentication

### Tournament Service
- Create Tournament
- View All Tournaments
- View Tournament by ID
- Only ORGANIZER can create tournaments

### Team Service
- Create Team
- Join Team
- Register Team for Tournament
- View Team Members
- Inter-service communication using OpenFeign
- Circuit Breaker using Resilience4j

### Notification Service
- Scheduled Tournament Reminder Generation
- Fetch Team Registrations
- Fetch Tournament Details
- AI-generated reminders using Spring AI & OpenAI
- Logging using SLF4J

---

# 🛠 Tech Stack

- Java 21
- Spring Boot
- Spring Security
- Spring Cloud Gateway
- Eureka Service Discovery
- OpenFeign
- Resilience4j Circuit Breaker
- Spring Data JPA
- PostgreSQL
- JWT
- Spring AI
- OpenAI API
- Maven
- Lombok

---

# 📁 Project Structure

```
Sports-Tournament-Microservices
│
├── service-registry
├── api-gateway
├── auth-service
├── tournament-service
├── team-service
└── notification-service
```

---

# 🔄 Request Flow

## Login Flow

```
Client
   │
   ▼
API Gateway
   │
   ▼
Auth Service
   │
   ▼
Validate Credentials
   │
   ▼
Generate JWT
   │
   ▼
Return Token
```

---

## Create Tournament Flow

```
Client
   │
JWT Token
   │
   ▼
API Gateway
   │
   ▼
Tournament Service
   │
JWT Filter
   │
SecurityContextHolder
   │
   ▼
Tournament Controller
   │
   ▼
Tournament Service
   │
   ▼
PostgreSQL
```

---

## Team Registration Flow

```
Player
   │
   ▼
API Gateway
   │
   ▼
Team Service
   │
   ▼
OpenFeign
   │
   ▼
Tournament Service
   │
   ▼
Register Team
```

---

## Notification Flow

```
Scheduler
   │
   ▼
Notification Service
   │
   ├────────► Team Service
   │
   ├────────► Tournament Service
   │
   └────────► OpenAI API
                │
                ▼
      AI Reminder Generated
```

---

# 🔐 Authentication & Authorization

- JWT-based Authentication
- Stateless Security
- Role-Based Authorization
- Spring Security
- Custom JWT Filter
- BCrypt Password Encoding

---

# 🌐 Inter-Service Communication

The project uses **OpenFeign** for communication between microservices.

- Team Service → Tournament Service
- Notification Service → Team Service
- Notification Service → Tournament Service

---

# ⚡ Resilience

Implemented **Resilience4j Circuit Breaker** to prevent cascading failures.

If Tournament Service becomes unavailable:

- Circuit opens after repeated failures
- Fallback method is executed
- User receives a meaningful response
- Prevents unnecessary repeated requests

---
