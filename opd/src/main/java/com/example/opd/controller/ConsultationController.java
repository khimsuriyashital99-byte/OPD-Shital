package com.example.opd.controller;


import com.example.opd.model.Consultation;
import com.example.opd.repository.ConsultationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultations")
@CrossOrigin(origins = "http://localhost:4200")
public class ConsultationController {

    private final ConsultationRepository repository;

    public ConsultationController(ConsultationRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Consultation save(@RequestBody Consultation consultation) {
        consultation.setCompleted(true);
        return repository.save(consultation);
    }

    @GetMapping
    public List<Consultation> getAll() {
        return repository.findAll();
    }



}
