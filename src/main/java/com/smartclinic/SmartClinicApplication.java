package com.smartclinic;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.smartclinic.model.Admin;
import com.smartclinic.model.Doctor;
import com.smartclinic.model.Patient;
import com.smartclinic.repository.AdminRepository;
import com.smartclinic.repository.DoctorRepository;
import com.smartclinic.repository.PatientRepository;
import java.time.LocalTime;
import java.util.List;

@SpringBootApplication
public class SmartClinicApplication {
    public static void main(String[] args) { SpringApplication.run(SmartClinicApplication.class, args); }

    @Bean PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean CommandLineRunner seedData(AdminRepository admins, DoctorRepository doctors,
            PatientRepository patients, PasswordEncoder encoder) {
        return args -> {
            if (admins.findByUsername("admin").isEmpty()) {
                Admin admin = new Admin(); admin.setUsername("admin");
                admin.setEmail("admin@smartclinic.com"); admin.setPassword(encoder.encode("Admin@123"));
                admins.save(admin);
            }
            if (doctors.count() == 0) {
                doctors.save(doctor("Dr. Ananya Rao", "Cardiology", "ananya@smartclinic.com", "Doctor@123", List.of(LocalTime.of(9,0), LocalTime.of(10,0), LocalTime.of(11,0), LocalTime.of(14,0))));
                doctors.save(doctor("Dr. Karthik Iyer", "Dermatology", "karthik@smartclinic.com", "Doctor@123", List.of(LocalTime.of(9,30), LocalTime.of(10,30), LocalTime.of(13,30), LocalTime.of(15,0))));
                doctors.save(doctor("Dr. Meera Nair", "General Medicine", "meera@smartclinic.com", "Doctor@123", List.of(LocalTime.of(8,30), LocalTime.of(11,30), LocalTime.of(14,30), LocalTime.of(16,0))));
            }
            if (patients.count() == 0) {
                for (int i=1;i<=5;i++) { Patient p = new Patient(); p.setName("Sample Patient " + i); p.setEmail("patient"+i+"@example.com"); p.setPhone("900000000"+i); p.setAddress("Madurai, Tamil Nadu"); p.setPassword(encoder.encode("Patient@123")); patients.save(p); }
            }
        };
    }
    private Doctor doctor(String name, String specialty, String email, String password, List<LocalTime> times) {
        Doctor d = new Doctor(); d.setName(name); d.setSpecialty(specialty); d.setEmail(email);
        d.setPassword(new BCryptPasswordEncoder().encode(password)); d.setAvailableTimes(times); d.setPhone("9876543210");
        return d;
    }
}
