USE cms;
-- The application seeds one admin, three doctors and five patient records on first startup.
-- This script adds appointment examples after the application has created the tables.
INSERT INTO appointment (doctor_id, patient_id, appointment_time, status, reason)
SELECT d.id, p.id, '2026-12-23 09:00:00', 'BOOKED', 'Routine cardiac consultation'
FROM doctor d JOIN patient p ON p.email='patient1@example.com'
WHERE d.email='ananya@smartclinic.com'
AND NOT EXISTS (SELECT 1 FROM appointment a WHERE a.doctor_id=d.id AND a.appointment_time='2026-12-23 09:00:00');
INSERT INTO appointment (doctor_id, patient_id, appointment_time, status, reason)
SELECT d.id, p.id, '2026-12-23 10:00:00', 'BOOKED', 'Follow-up consultation'
FROM doctor d JOIN patient p ON p.email='patient2@example.com'
WHERE d.email='ananya@smartclinic.com'
AND NOT EXISTS (SELECT 1 FROM appointment a WHERE a.doctor_id=d.id AND a.appointment_time='2026-12-23 10:00:00');
INSERT INTO appointment (doctor_id, patient_id, appointment_time, status, reason)
SELECT d.id, p.id, '2026-12-23 09:30:00', 'BOOKED', 'Skin consultation'
FROM doctor d JOIN patient p ON p.email='patient3@example.com'
WHERE d.email='karthik@smartclinic.com'
AND NOT EXISTS (SELECT 1 FROM appointment a WHERE a.doctor_id=d.id AND a.appointment_time='2026-12-23 09:30:00');
INSERT INTO appointment (doctor_id, patient_id, appointment_time, status, reason)
SELECT d.id, p.id, '2026-12-24 11:30:00', 'BOOKED', 'General health check'
FROM doctor d JOIN patient p ON p.email='patient4@example.com'
WHERE d.email='meera@smartclinic.com'
AND NOT EXISTS (SELECT 1 FROM appointment a WHERE a.doctor_id=d.id AND a.appointment_time='2026-12-24 11:30:00');
INSERT INTO appointment (doctor_id, patient_id, appointment_time, status, reason)
SELECT d.id, p.id, '2026-12-24 14:00:00', 'BOOKED', 'Cardiology review'
FROM doctor d JOIN patient p ON p.email='patient5@example.com'
WHERE d.email='ananya@smartclinic.com'
AND NOT EXISTS (SELECT 1 FROM appointment a WHERE a.doctor_id=d.id AND a.appointment_time='2026-12-24 14:00:00');
