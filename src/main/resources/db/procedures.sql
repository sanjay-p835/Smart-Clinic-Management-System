USE cms;
DROP PROCEDURE IF EXISTS GetDailyAppointmentReportByDoctor;
DELIMITER $$
CREATE PROCEDURE GetDailyAppointmentReportByDoctor(IN report_date DATE)
BEGIN
  SELECT d.id AS doctor_id, d.name AS doctor_name, COUNT(a.id) AS appointment_count,
         GROUP_CONCAT(CONCAT(TIME_FORMAT(a.appointment_time, '%H:%i'), ' - ', p.name) ORDER BY a.appointment_time SEPARATOR '; ') AS appointments
  FROM doctor d LEFT JOIN appointment a ON a.doctor_id=d.id AND DATE(a.appointment_time)=report_date
  LEFT JOIN patient p ON p.id=a.patient_id
  GROUP BY d.id,d.name ORDER BY d.name;
END$$
DROP PROCEDURE IF EXISTS GetDoctorWithMostPatientsByMonth$$
CREATE PROCEDURE GetDoctorWithMostPatientsByMonth(IN report_year INT, IN report_month INT)
BEGIN
  SELECT d.id AS doctor_id,d.name AS doctor_name,COUNT(DISTINCT a.patient_id) AS patient_count
  FROM doctor d JOIN appointment a ON a.doctor_id=d.id
  WHERE YEAR(a.appointment_time)=report_year AND MONTH(a.appointment_time)=report_month AND a.status='BOOKED'
  GROUP BY d.id,d.name ORDER BY patient_count DESC LIMIT 1;
END$$
DROP PROCEDURE IF EXISTS GetDoctorWithMostPatientsByYear$$
CREATE PROCEDURE GetDoctorWithMostPatientsByYear(IN report_year INT)
BEGIN
  SELECT d.id AS doctor_id,d.name AS doctor_name,COUNT(DISTINCT a.patient_id) AS patient_count
  FROM doctor d JOIN appointment a ON a.doctor_id=d.id
  WHERE YEAR(a.appointment_time)=report_year AND a.status='BOOKED'
  GROUP BY d.id,d.name ORDER BY patient_count DESC LIMIT 1;
END$$
DELIMITER ;
