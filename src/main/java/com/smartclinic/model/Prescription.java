package com.smartclinic.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
import java.util.List;

@Document(collection="prescriptions")
public class Prescription {
    @Id private String id; private Long appointmentId; private Long patientId; private String patientName;
    private String doctorName; private List<String> medication; private String instructions; private Instant createdAt=Instant.now();
    public String getId(){return id;} public Long getAppointmentId(){return appointmentId;} public void setAppointmentId(Long v){appointmentId=v;}
    public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;} public String getPatientName(){return patientName;} public void setPatientName(String v){patientName=v;}
    public String getDoctorName(){return doctorName;} public void setDoctorName(String v){doctorName=v;} public List<String> getMedication(){return medication;} public void setMedication(List<String> v){medication=v;}
    public String getInstructions(){return instructions;} public void setInstructions(String v){instructions=v;} public Instant getCreatedAt(){return createdAt;}
}
