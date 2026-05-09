package com.example.opd.service;


import com.example.opd.model.Patient;
import com.example.opd.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient save(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> getAll() {
        return patientRepository.findAll();
    }

    public List<Patient> search(String keyword) {
        return patientRepository
                .findByNameContainingIgnoreCaseOrPhoneContaining(keyword, keyword);
    }
}