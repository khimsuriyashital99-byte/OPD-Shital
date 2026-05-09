package com.example.opd.controller;


import com.example.opd.model.Appointment;
import com.example.opd.repository.AppointmentRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "http://localhost:4200")
public class AppointmentController {

    private final AppointmentRepository repository;

    public AppointmentController(AppointmentRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Appointment save(@RequestBody Appointment appointment) {
        appointment.setStatus("BOOKED");
        return repository.save(appointment);
    }
    @GetMapping("/today")
    public List<Appointment> getTodayAppointments() {

        LocalDate today = LocalDate.now();

        LocalDateTime start = today.atStartOfDay();

        LocalDateTime end = today.atTime(LocalTime.MAX);

        return repository.findByAppointmentTimeBetween(start, end);
    }
    @GetMapping
    public List<Appointment> getAll() {
        return repository.findAll();
    }
}