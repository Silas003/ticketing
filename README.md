# Event Management API

A Spring Boot 3.5 application for managing events, tickets, and user authentication using JWT.

---

## Features

- User registration & login with JWT-based authentication  
- Create, list, and manage events  
- Book and scan tickets  
- Dashboard insights for events (tickets sold, attendance)  
- In-memory H2 database (configurable for production)  
- Caffeine cache for improved performance  
- Dockerized for containerized deployment

---

## Tech Stack

- **Java 21**  
- **Spring Boot 3.5 (Web, Security, JPA, Cache)**  
- **JWT (io.jsonwebtoken 0.11.5)**  
- **H2 Database (in-memory)**  
- **Maven** for build & dependency management  
- **Docker** for containerization

---


### Run Locally

```bash
# Clone repo
git clone <repo-url>
cd ticketing

# Build and run
mvn spring-boot:run

