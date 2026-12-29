# Fitness & Activity Tracking System

A scalable, API-first backend application built with **Java** and **Spring Boot** for tracking user fitness activities and generating personalized recommendations.

## 🚀 Key Features
- **Authentication & Security:** Stateless authentication and Role-Based Access Control (RBAC) powered by Spring Security and JWT.
- **Activity Management:** RESTful endpoints to log, retrieve, and manage user workout sessions, duration, calories burned, and custom metrics.
- **Recommendation Engine:** Generates personalized fitness recommendations mapped to logged activities and user profiles.
- **API Documentation & Testing:** Interactive API documentation via Swagger UI and tested collections included in `.postman`.
- **Containerization:** Ready for containerized deployment using Docker.

## 🛠️ Tech Stack
- **Language:** Java
- **Framework:** Spring Boot, Spring Security, Spring Data JPA / Hibernate
- **Database:** MySQL
- **Tools:** JWT, Swagger, Postman, Docker, Maven

## 📂 Project Structure
- `controller/` – REST API endpoints (`AuthController`, `ActivityController`, `RecommendationController`)
- `service/` – Core business logic and recommendation processing
- `repository/` – Spring Data JPA database interfaces
- `model/` – JPA entities (`User`, `Activity`, `Recommendation`, `ActivityType`)
- `dto/` – Request and response data transfer objects

## ⚙️ How to Run Locally
1. Clone the repository:
   ```bash
   git clone https://github.com
   ```
2. Configure your MySQL database credentials in `src/main/resources/application.properties`.
3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
