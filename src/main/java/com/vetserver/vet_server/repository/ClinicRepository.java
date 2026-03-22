package com.vetserver.vet_server.repository;
import com.vetserver.vet_server.model.Clinic;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClinicRepository extends JpaRepository<Clinic, Long> {
}
