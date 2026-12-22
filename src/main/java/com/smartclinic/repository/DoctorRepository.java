package com.smartclinic.repository;
import com.smartclinic.model.Doctor; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface DoctorRepository extends JpaRepository<Doctor,Long>{ Optional<Doctor> findByEmail(String email); List<Doctor> findByNameContainingIgnoreCase(String name); List<Doctor> findBySpecialtyIgnoreCase(String specialty); }
