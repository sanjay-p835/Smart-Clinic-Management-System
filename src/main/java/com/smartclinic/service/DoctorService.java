package com.smartclinic.service;
import com.smartclinic.model.Doctor; import com.smartclinic.repository.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service; import java.time.*; import java.util.*;
@Service public class DoctorService {
 private final DoctorRepository doctors; private final AppointmentRepository appointments; private final PasswordEncoder encoder;
 public DoctorService(DoctorRepository d,AppointmentRepository a,PasswordEncoder e){doctors=d;appointments=a;encoder=e;}
 public List<Doctor> search(String name,String specialty,String time){List<Doctor> result=doctors.findAll();if(name!=null&&!name.isBlank())result=result.stream().filter(d->d.getName().toLowerCase().contains(name.toLowerCase())).toList();if(specialty!=null&&!specialty.isBlank())result=result.stream().filter(d->d.getSpecialty().equalsIgnoreCase(specialty)).toList();if(time!=null&&!time.isBlank()){LocalTime t=LocalTime.parse(time);result=result.stream().filter(d->d.getAvailableTimes().contains(t)).toList();}return result;}
 public List<LocalTime> getAvailableTimeSlots(Long id,LocalDate date){Doctor d=doctors.findById(id).orElseThrow(()->new NoSuchElementException("Doctor not found"));return d.getAvailableTimes().stream().filter(t->!appointments.existsByDoctorIdAndAppointmentTimeAndStatus(id,LocalDateTime.of(date,t),"BOOKED")).toList();}
 public Doctor create(Doctor d){if(d.getPassword()==null||d.getPassword().isBlank())d.setPassword(encoder.encode("Doctor@123"));else d.setPassword(encoder.encode(d.getPassword()));return doctors.save(d);}
 public boolean validateCredentials(String email,String password){return doctors.findByEmail(email).map(d->encoder.matches(password,d.getPassword())).orElse(false);}
 public Map<String,Object> validateLoginCredentials(String email,String password){boolean valid=validateCredentials(email,password);Map<String,Object> response=new LinkedHashMap<>();response.put("success",valid);response.put("message",valid?"Doctor credentials verified":"Invalid doctor credentials");return response;}
 public Doctor byEmail(String email){return doctors.findByEmail(email).orElseThrow(()->new NoSuchElementException("Doctor not found"));}
}
