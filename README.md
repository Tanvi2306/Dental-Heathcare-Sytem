# Dental Backend (Spring Boot)

This project is a starter Spring Boot backend for the React frontend you provided.

Features:
- Java 21, Spring Boot 3.2.x
- MySQL (configure in `src/main/resources/application.yml`)
- JPA Entities: Appointment, DentistUser
- Authentication with JWT (endpoints: `/api/auth/login`, `/api/auth/register`)
- Appointments REST endpoints: `/api/appointments`
- Simple rule-based recommendation endpoint: `/api/recommendation`
- Dashboard overview endpoint: `/api/dashboard/overview`
- OpenAPI (Swagger UI) available at `/swagger-ui.html` after running

Quick start:
1. Install Java 21 and Maven.
2. Create a MySQL database `dental_db` and update `application.yml` with your username/password.
3. Build & run:
   ```bash
   mvn -U clean package
   java -jar target/dental-backend-0.0.1-SNAPSHOT.jar
   ```
4. Register a dentist (POST `/api/auth/register`) then login to get a JWT for protected endpoints.

Notes:
- The JWT secret in `application.yml` must be replaced with a secure value in production.
- This project is intended as a working scaffold; expand validation and error handling as needed.

