package com.vetserver.vet_server.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String mobile;
    private LocalDate dateOfBirth;
    private String registrationNumber;
    private int yearsOfExperience;
    private String specialization;

    // Address fields
    private String state;
    private String district;
    private String block;
    private String pinCode;
    private String addressLine1;
    private String addressLine2;
    private String landmark;

    // Images
    private String profileImageUrl;
    private String signatureImageUrl;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "clinic_id", referencedColumnName = "id")
    private Clinic clinic;


}
