package com.smartclinic.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity @Table(name="appointment")
public class Appointment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false, fetch=FetchType.EAGER) @JoinColumn(name="doctor_id", nullable=false) private Doctor doctor;
    @ManyToOne(optional=false, fetch=FetchType.EAGER) @JoinColumn(name="patient_id", nullable=false) private Patient patient;
    @NotNull @Column(name="appointment_time", nullable=false) private LocalDateTime appointmentTime;
    @Column(nullable=false) private String status="BOOKED";
    private String reason;
    public Long getId(){return id;} public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
    public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;} public LocalDateTime getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(LocalDateTime v){appointmentTime=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;} public String getReason(){return reason;} public void setReason(String v){reason=v;}
    public LocalDateTime getEndTime(){return appointmentTime == null ? null : appointmentTime.plusMinutes(30);}
}
