# Smart Clinic Database Design

## MySQL relational schema

### `admin`
- `id BIGINT` — primary key, auto-increment, NOT NULL.
- `username VARCHAR(255)` — NOT NULL, UNIQUE.
- `email VARCHAR(255)` — NOT NULL, UNIQUE.
- `password VARCHAR(255)` — NOT NULL; stores a BCrypt hash, never plain text.

### `doctor`
- `id BIGINT` — primary key, auto-increment, NOT NULL.
- `name VARCHAR(255)` — NOT NULL.
- `specialty VARCHAR(255)` — NOT NULL.
- `email VARCHAR(255)` — NOT NULL, UNIQUE.
- `password VARCHAR(255)` — NOT NULL; BCrypt hash.
- `phone VARCHAR(255)` — optional.

### `doctor_available_times`
- `doctor_id BIGINT` — NOT NULL, foreign key to `doctor(id)`.
- `available_time TIME` — NOT NULL. This table is created by JPA `@ElementCollection`.

### `patient`
- `id BIGINT` — primary key, auto-increment, NOT NULL.
- `name VARCHAR(255)` — NOT NULL.
- `email VARCHAR(255)` — NOT NULL, UNIQUE.
- `phone VARCHAR(255)` — NOT NULL, UNIQUE.
- `address VARCHAR(255)` — NOT NULL.
- `password VARCHAR(255)` — NOT NULL; BCrypt hash.

### `appointment`
- `id BIGINT` — primary key, auto-increment, NOT NULL.
- `doctor_id BIGINT` — NOT NULL, foreign key to `doctor(id)`.
- `patient_id BIGINT` — NOT NULL, foreign key to `patient(id)`.
- `appointment_time DATETIME` — NOT NULL.
- `status VARCHAR(255)` — NOT NULL; defaults to `BOOKED`.
- `reason VARCHAR(255)` — optional.

The `doctor_id` and `patient_id` foreign keys ensure appointments reference existing records. A doctor's available times are stored separately because one doctor can have multiple time slots.

## MongoDB collection: `prescriptions`

Example document:

```json
{
  "_id": "665f1c9a8c4a1b21d7f00001",
  "appointmentId": 12,
  "patientId": 5,
  "patientName": "Sample Patient 5",
  "doctorName": "Dr. Ananya Rao",
  "medication": ["Medicine A 10mg - once daily", "Medicine B - after meals"],
  "instructions": "Take medication as directed and return for review.",
  "createdAt": "2026-12-22T09:00:00Z"
}
```

MongoDB is suitable for prescription records because the medication list and clinical instructions may vary in structure over time. `appointmentId` and `patientId` link the document to relational records at the application level.
