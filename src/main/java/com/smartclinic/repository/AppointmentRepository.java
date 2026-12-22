package com.smartclinic.repository;
import com.smartclinic.model.Appointment; import org.springframework.data.jpa.repository.JpaRepository; import java.time.LocalDateTime; import java.util.*;
public interface AppointmentRepository extends JpaRepository<Appointment,Long>{
 List<Appointment> findByDoctorIdAndAppointmentTimeBetweenOrderByAppointmentTime(Long doctorId,LocalDateTime start,LocalDateTime end);
 List<Appointment> findByDoctorIdOrderByAppointmentTimeDesc(Long doctorId);
 List<Appointment> findByPatientIdOrderByAppointmentTimeDesc(Long patientId);
 boolean existsByDoctorIdAndAppointmentTimeAndStatus(Long doctorId,LocalDateTime time,String status);
}
