package com.smartclinic.dto;
import jakarta.validation.constraints.NotBlank;
public class LoginRequest { @NotBlank private String email; @NotBlank private String password; @NotBlank private String role;
 public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPassword(){return password;} public void setPassword(String v){password=v;} public String getRole(){return role;} public void setRole(String v){role=v;} }
