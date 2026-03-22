package com.vetserver.vet_server.service;
import com.vetserver.vet_server.model.Doctor;
import com.vetserver.vet_server.repository.DoctorRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public Doctor registerDoctor(Doctor doctor, HttpServletRequest request) {
        doctor.setCreateIp(request.getRemoteAddr());
        doctor.setCreateDate(LocalDateTime.now());
        doctor.setCreatedBy("system"); // or logged-in user
        return doctorRepository.save(doctor);
    }

}
