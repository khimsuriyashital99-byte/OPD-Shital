package com.example.opd.controller;


import com.example.opd.model.Patient;
import com.example.opd.repository.PatientRepository;
import com.example.opd.service.PatientService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "http://localhost:4200")
public class PatientController {

    private final PatientService patientService;
    private final PatientRepository repository;

    public PatientController(PatientService patientService, PatientRepository repository) {
        this.patientService = patientService;
        this.repository = repository;
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return patientService.save(patient);
    }

   /* @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAll();
    }*/

    @GetMapping("/search")
    public List<Patient> search(@RequestParam String keyword) {
        return patientService.search(keyword);
    }

    @GetMapping
    public Page<Patient> getPatients(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);

        if (!keyword.isEmpty()) {
            return repository
                    .findByNameContainingIgnoreCaseOrPhoneContaining(
                            keyword,
                            keyword,
                            pageable
                    );
        }

        return repository.findAll(pageable);
    }
}