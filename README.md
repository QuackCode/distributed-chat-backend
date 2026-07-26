# Distributed Chat Backend

A distributed, scalable real-time chat backend built with **Spring Boot**, **WebSockets**, **Redis Pub/Sub**, *
*PostgreSQL**, **Docker**, and **JWT authentication**.

![Java](https://img.shields.io/badge/Java-21-blue)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-green)
![WebSocket](https://img.shields.io/badge/WebSocket-STOMP-orange)
![Redis](https://img.shields.io/badge/Redis-Pub%2FSub-red)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Docker](https://img.shields.io/badge/Docker-Containerized-2496ED)

This project demonstrates how multiple Spring Boot server instances synchronize real-time chat messages through Redis
Pub/Sub while providing persistent storage and secure JWT-based authentication. This project explores distributed
systems concepts including real-time communication, authentication, message synchronization, persistent storage, and
containerized deployment.

---

## Features

- 🔐 User registration and login with JWT authentication
- 💬 Real-time messaging using WebSockets (STOMP)
- 👥 Chat room support
- 🗄️ Persistent storage of users, rooms, and messages in PostgreSQL
- 🔄 Multi-server message synchronization using Redis Pub/Sub
- 🐳 Dockerized infrastructure for PostgreSQL and Redis
- 🌐 Browser-based frontend for testing and demonstration

---

## System Architecture

The application consists of multiple Spring Boot backend servers connected through Redis Pub/Sub. Clients communicate
with the backend using WebSockets, while PostgreSQL stores application data such as users, chat rooms, and chat history.

```
                 Browser Clients
                        │
               WebSocket + JWT
                        │
        ┌───────────────┴───────────────┐
        │                               │
   Spring Boot #1                 Spring Boot #2
        │                               │
        └──────── Redis Pub/Sub ────────┘
                      │
                 PostgreSQL
```

---

## Technology Stack

| Category                | Technology              |
|-------------------------|-------------------------|
| Language                | Java 21                 |
| Framework               | Spring Boot             |
| Security                | Spring Security, JWT    |
| Database                | PostgreSQL              |
| Real-Time Communication | WebSocket (STOMP)       |
| Message Synchronization | Redis Pub/Sub           |
| Build Tool              | Maven                   |
| Containerization        | Docker & Docker Compose |

---

## Implementation Highlights

### JWT Authentication

Users authenticate through a login endpoint and receive a JSON Web Token (JWT). Protected endpoints validate the token
using Spring Security, allowing the server to identify authenticated users without relying on client-provided usernames.

### Real-Time Messaging

Clients establish WebSocket connections and subscribe to chat room topics. Messages are delivered instantly to all
connected users without requiring page refreshes.

### Distributed Message Synchronization

Multiple backend instances remain synchronized through Redis Pub/Sub. When one server receives a message, it publishes
the event to Redis so every connected server broadcasts the same message to its local WebSocket clients.

### Persistent Storage

User accounts, chat rooms, and chat messages are stored in PostgreSQL using Spring Data JPA, allowing chat history to
persist across server restarts.

---

## Running the Project

### Prerequisites

- Java 21
- Maven
- Docker Desktop

### Start Infrastructure

```bash
docker compose up
```

### Start Backend Servers

Run one or more Spring Boot instances from your IDE or command line.

Example:

- Backend 1 → Port 8080
- Backend 2 → Port 8081

### Access the Application

Open the provided frontend in a browser and log in with a registered account to begin chatting.

---

## Screenshots

<img width="1278" height="1196" alt="Screenshot 2026-07-25 191021" src="https://github.com/user-attachments/assets/2d0d1d29-e5e3-4932-96f4-728899d988fe" />

<img width="2016" height="1238" alt="Screenshot 2026-07-25 191059" src="https://github.com/user-attachments/assets/1f94d321-21a8-4bd5-a9e9-3edebb87e4d7" />

[Distributed.Chat.Backend.Project.Presentation.pdf](https://github.com/user-attachments/files/30390799/Distributed.Chat.Backend.Project.Presentation.pdf)

---

## Future Improvements

- Cloud deployment (AWS)
- Role-based room permissions
- Private messaging
- Typing indicators
- Read receipts
- Horizontal auto-scaling
- Kubernetes deployment
