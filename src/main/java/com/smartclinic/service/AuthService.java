package com.smartclinic.service;
import com.smartclinic.dto.*; import com.smartclinic.model.*; import com.smartclinic.repository.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service; import java.util.*;
@Service public class AuthService {
 private final AdminRepository admins; private final DoctorRepository doctors; private final PatientRepository patients; private final PasswordEncoder encoder; private final TokenService tokens;
 public AuthService(AdminRepository a,DoctorRepository d,PatientRepository p,PasswordEncoder e,TokenService t){admins=a;doctors=d;patients=p;encoder=e;tokens=t;}
 public Map<String,Object> login(LoginRequest r){String role=r.getRole().toUpperCase(Locale.ROOT); boolean valid=false; String display=r.getEmail();
  if(role.equals("ADMIN")){Optional<Admin> u=admins.findByEmail(r.getEmail()); if(u.isEmpty()&&r.getEmail().equalsIgnoreCase("admin"))u=admins.findByUsername("admin"); valid=u.isPresent()&&encoder.matches(r.getPassword(),u.get().getPassword());}
  else if(role.equals("DOCTOR")){Optional<Doctor> u=doctors.findByEmail(r.getEmail());valid=u.isPresent()&&encoder.matches(r.getPassword(),u.get().getPassword());if(u.isPresent())display=u.get().getName();}
  else if(role.equals("PATIENT")){Optional<Patient> u=patients.findByEmail(r.getEmail());valid=u.isPresent()&&encoder.matches(r.getPassword(),u.get().getPassword());if(u.isPresent())display=u.get().getName();}
  if(!valid)throw new IllegalArgumentException("Invalid login credentials"); Map<String,Object> out=new LinkedHashMap<>();out.put("token",tokens.generateToken(r.getEmail(),role));out.put("role",role);out.put("name",display);return out;
 }
}
