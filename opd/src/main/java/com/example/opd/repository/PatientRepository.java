package com.example.opd.repository;


import com.example.opd.model.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Page<Patient> findByNameContainingIgnoreCaseOrPhoneContaining(String name, String phone, Pageable pageable);
    List<Patient> findByNameContainingIgnoreCaseOrPhoneContaining(String name, String phone);

}
