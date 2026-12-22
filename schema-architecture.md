# Smart Clinic — Schema and Architecture

## 1. Architecture Summary

Smart Clinic follows a three-tier architecture. The presentation tier is a responsive browser interface rendered by Thymeleaf and supported by HTML, CSS and JavaScript. The application tier is a Spring Boot service that exposes REST endpoints, validates JWT tokens, applies business rules and coordinates persistence. The data tier uses MySQL for relational clinic records and MongoDB for flexible prescription documents. Spring Data JPA manages the MySQL entities while Spring Data MongoDB manages prescription documents.

## 2. Numbered Request / Response Flow

1. A user opens the login page and chooses the Admin, Doctor or Patient portal.
2. The browser sends the submitted credentials and role to `POST /api/auth/login`.
3. `AuthController` delegates credential verification to `AuthService`; passwords are checked using BCrypt.
4. `TokenService` generates a signed JWT containing the user's email and role.
5. The browser stores the token for the session and opens the role-specific Thymeleaf dashboard route.
6. The dashboard JavaScript calls the REST API and sends the JWT in the `Authorization: Bearer` header.
7. The controller validates the token and role before allowing protected operations.
8. Service classes apply business rules, such as filtering doctor availability, preventing duplicate bookings and associating appointments with the authenticated patient.
9. JPA repositories read or write doctors, patients, admins and appointments in MySQL. Relationships are represented by foreign keys.
10. Prescription operations use the MongoDB repository to store and retrieve prescription documents.
11. Controllers return a structured JSON response with an HTTP status code; the browser updates the page.

## 3. Data Store Responsibilities

- **MySQL:** `admin`, `doctor`, `doctor_available_times`, `patient`, and `appointment` tables.
- **MongoDB:** `prescriptions` collection. Prescription documents can contain medication arrays and free-text instructions without requiring relational schema changes.
