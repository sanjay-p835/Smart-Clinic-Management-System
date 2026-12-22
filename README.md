# Smart Clinic Management System — IBM Java Developer Capstone

A three-tier clinic management application built with Java 17, Spring Boot, Thymeleaf, JavaScript, MySQL, MongoDB and JWT authentication. It includes role-specific Admin, Doctor and Patient portals.

## Features

- Admin login, doctor directory, doctor creation, name search, specialty and availability filters.
- Doctor login, appointment list, patient-name search, date filter and prescription history view.
- Patient login, doctor search by name/specialty, date-based available slots, appointment booking and appointment history.
- JWT access tokens, BCrypt password hashing, request validation and centralized API error responses.
- MySQL/JPA relational persistence and MongoDB prescription documents.
- Stored procedures for daily doctor appointment reports and monthly/yearly doctor patient counts.
- Multi-stage Dockerfile and GitHub Actions workflows for backend, frontend syntax and Dockerfile lint checks.

## Requirements

- Java 17 or newer
- Maven 3.9+
- MySQL 8+
- MongoDB 6+

Docker Desktop with Docker Compose is the easiest way to start both databases.

## Run with Docker Compose

From the project root:

```bash
docker compose up --build
```

Open `http://localhost:8080`. Stop the services with `Ctrl+C`, then run `docker compose down` when finished. Data persists in named Docker volumes.

## Run locally

1. Start MySQL and MongoDB.
2. Create the MySQL database: `CREATE DATABASE cms;`.
3. Check `src/main/resources/application.properties` and update the database username/password and MongoDB URI if needed.
4. Run:

```bash
mvn spring-boot:run
```

5. Open `http://localhost:8080`.

Hibernate creates/updates the relational tables. On first startup the app inserts one admin, three doctors and five sample patients. The passwords are BCrypt-hashed.

## Demo credentials

| Portal | Login | Password |
|---|---|---|
| Admin | `admin` (or `admin@smartclinic.com`) | `Admin@123` |
| Doctor | `ananya@smartclinic.com` | `Doctor@123` |
| Doctor | `karthik@smartclinic.com` | `Doctor@123` |
| Doctor | `meera@smartclinic.com` | `Doctor@123` |
| Patient | `patient1@example.com` | `Patient@123` |
| Patient | `patient2@example.com` through `patient5@example.com` | `Patient@123` |

These are development credentials only. Change them and the JWT secret before any real deployment. This capstone demo is not a production-ready clinical system and does not implement a complete regulatory/privacy compliance program.

## Database reports

After the application has started and created tables, run the SQL scripts in this order using the MySQL CLI:

```sql
SOURCE src/main/resources/db/sample-data.sql;
SOURCE src/main/resources/db/procedures.sql;
USE cms;
SHOW TABLES;
SELECT * FROM patient LIMIT 5;
CALL GetDailyAppointmentReportByDoctor('2026-12-23');
CALL GetDoctorWithMostPatientsByMonth(2026, 12);
CALL GetDoctorWithMostPatientsByYear(2026);
```

If running `SOURCE` from a different working directory, provide the full path to the SQL file. Re-running sample-data.sql avoids duplicate doctor/time pairs for its sample appointments.

## API examples

Use `curl.exe` in Windows PowerShell (not the `curl` alias). Login first and copy the `token` value from the JSON response.

```bash
curl.exe -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d "{\"email\":\"admin\",\"password\":\"Admin@123\",\"role\":\"ADMIN\"}"
```

Get all doctors:

```bash
curl.exe http://localhost:8080/api/doctors
```

Get doctors by specialty and time:

```bash
curl.exe "http://localhost:8080/api/doctors?specialty=Cardiology&time=09:00"
```

Get patient appointments (replace `PATIENT_JWT` with the patient token):

```bash
curl.exe http://localhost:8080/api/appointments/patient -H "Authorization: Bearer PATIENT_JWT"
```

Get doctor appointments (replace `DOCTOR_JWT` with the doctor token):

```bash
curl.exe http://localhost:8080/api/appointments/doctor -H "Authorization: Bearer DOCTOR_JWT"
```

## Required submission evidence

The course asks for six UI screenshots. Run the application and capture genuine screenshots into `submission/screenshots/`:

1. Admin login page (`/` with Admin selected).
2. Doctor login page (`/` with Doctor selected).
3. Patient login page (`/` with Patient selected).
4. Admin dashboard with the Add Doctor modal open and a doctor being entered.
5. Patient dashboard showing a doctor found using the name search.
6. Doctor dashboard showing the appointment list.

Also capture the actual MySQL and curl outputs requested by the course. Do not submit fabricated screenshots or terminal output.

## GitHub submission files

- `user_stories.md` — role-based user stories. The rubric also requests a public GitHub Issues link; create/publish corresponding issues in your repository and submit the repository's Issues URL.
- `schema-design.md` — MySQL and MongoDB schema design.
- `schema-architecture.md` — architecture summary and request/response flow.
- `src/main/java/com/smartclinic/model/Doctor.java`
- `src/main/java/com/smartclinic/model/Appointment.java`
- `src/main/java/com/smartclinic/controller/DoctorController.java`
- `src/main/java/com/smartclinic/service/AppointmentService.java`
- `src/main/java/com/smartclinic/controller/PrescriptionController.java`
- `src/main/java/com/smartclinic/repository/PatientRepository.java`
- `src/main/java/com/smartclinic/service/TokenService.java`
- `src/main/java/com/smartclinic/service/DoctorService.java`
- `Dockerfile`
- `.github/workflows/backend.yml`

## Project structure

```text
src/main/java/com/smartclinic/   Java models, repositories, services and controllers
src/main/resources/templates/    Thymeleaf login and role dashboards
src/main/resources/static/       CSS and JavaScript
src/main/resources/db/           Sample data and stored procedures
docs/                            Architecture, schema and user-story documentation
.github/workflows/               GitHub Actions workflows
submission/screenshots/          Add your real screenshots here
```
