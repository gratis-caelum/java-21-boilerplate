# Modern Spring Boot Boilerplate

A production-ready, highly scalable backend boilerplate template built with modern Java and Spring Boot architecture.

## 🛠 Tech Stack
- **Language:** Java 21 (Virtual Threads Enabled)
- **Framework:** Spring Boot 3.4.x
- **Build Tool:** Gradle (Kotlin DSL)
- **Database:** PostgreSQL 16 (Alpine-based Docker container)
- **ORM & Query:** Spring Data JPA + QueryDSL 5.1
- **Architecture:** Domain-Driven / Package-by-Feature

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK) 21** or higher
- **Docker Desktop** (for local infrastructure)

### 1. Spin up Local Database
Run the following command in the project root directory to launch the PostgreSQL container:
```bash
docker compose up -d