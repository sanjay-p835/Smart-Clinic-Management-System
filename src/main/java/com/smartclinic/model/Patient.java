package com.smartclinic.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity @Table(name="patient")
public class Patient {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank @Column(nullable=false) private String name;
    @Email @NotBlank @Column(nullable=false, unique=true) private String email;
    @NotBlank @Column(nullable=false, unique=true) private String phone;
    @NotBlank @Column(nullable=false) private String address;
    @NotBlank @JsonProperty(access=JsonProperty.Access.WRITE_ONLY) @Column(nullable=false) private String password;
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getAddress(){return address;} public void setAddress(String v){address=v;} public String getPassword(){return password;} public void setPassword(String v){password=v;}
}
