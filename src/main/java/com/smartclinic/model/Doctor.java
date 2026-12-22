package com.smartclinic.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="doctor")
public class Doctor {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank @Column(nullable=false) private String name;
    @NotBlank @Column(nullable=false) private String specialty;
    @Email @NotBlank @Column(nullable=false, unique=true) private String email;
    @NotBlank @JsonProperty(access=JsonProperty.Access.WRITE_ONLY) @Column(nullable=false) private String password;
    private String phone;
    @ElementCollection(fetch=FetchType.EAGER) @CollectionTable(name="doctor_available_times", joinColumns=@JoinColumn(name="doctor_id"))
    @Column(name="available_time", nullable=false) private List<LocalTime> availableTimes = new ArrayList<>();
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public String getSpecialty(){return specialty;} public void setSpecialty(String v){specialty=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public List<LocalTime> getAvailableTimes(){return availableTimes;} public void setAvailableTimes(List<LocalTime> v){availableTimes=v;}
}
