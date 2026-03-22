package com.vetserver.vet_server.controller;
import com.vetserver.vet_server.model.Doctor;
import com.vetserver.vet_server.service.DoctorService;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/doctors")
public class DoctorController {
    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping("/register")
    public Doctor registerDoctor(@RequestBody Doctor doctor) {
        return doctorService.registerDoctor(doctor);
    }

}
