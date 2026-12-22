package com.smartclinic.dto;
import jakarta.validation.constraints.*; import java.util.List;
public class PrescriptionRequest { @NotNull private Long appointmentId; @NotEmpty private List<@NotBlank String> medication; private String instructions;
 public Long getAppointmentId(){return appointmentId;} public void setAppointmentId(Long v){appointmentId=v;} public List<String> getMedication(){return medication;} public void setMedication(List<String> v){medication=v;} public String getInstructions(){return instructions;} public void setInstructions(String v){instructions=v;} }
