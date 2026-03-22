package com.vetserver.vet_server.repository;

import com.vetserver.vet_server.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
