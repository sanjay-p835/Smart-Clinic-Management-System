package com.smartclinic.service;
import com.smartclinic.dto.AppointmentRequest; import com.smartclinic.model.*; import com.smartclinic.repository.*; import org.springframework.stereotype.Service; import java.time.*; import java.util.*;
@Service public class AppointmentService {
 private final AppointmentRepository appointments;private final DoctorRepository doctors;private final PatientRepository patients;
 public AppointmentService(AppointmentRepository a,DoctorRepository d,PatientRepository p){appointments=a;doctors=d;patients=p;}
 public Appointment book(Long patientId,AppointmentRequest request){Doctor d=doctors.findById(request.getDoctorId()).orElseThrow(()->new NoSuchElementException("Doctor not found"));Patient p=patients.findById(patientId).orElseThrow(()->new NoSuchElementException("Patient not found"));LocalDateTime at=request.getAppointmentTime();if(!d.getAvailableTimes().contains(at.toLocalTime()))throw new IllegalArgumentException("Selected time is not in doctor's availability");if(appointments.existsByDoctorIdAndAppointmentTimeAndStatus(d.getId(),at,"BOOKED"))throw new IllegalArgumentException("This time slot is already booked");Appointment a=new Appointment();a.setDoctor(d);a.setPatient(p);a.setAppointmentTime(at);a.setReason(request.getReason());return appointments.save(a);}
 public List<Appointment> forDoctorOnDate(Long id,LocalDate date){return appointments.findByDoctorIdAndAppointmentTimeBetweenOrderByAppointmentTime(id,date.atStartOfDay(),date.plusDays(1).atStartOfDay().minusNanos(1));}
 public List<Appointment> forDoctor(Long id){return appointments.findByDoctorIdOrderByAppointmentTimeDesc(id);} public List<Appointment> forPatient(Long id){return appointments.findByPatientIdOrderByAppointmentTimeDesc(id);}
}
