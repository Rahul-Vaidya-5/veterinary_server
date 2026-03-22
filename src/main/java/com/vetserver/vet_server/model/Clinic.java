package com.vetserver.vet_server.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Clinic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clinicName;
    private String addressLine1;
    private String addressLine2;
    private String district;
    private String block;
    private String pinCode;
    private String landmark;
    private String clinicImageUrl;
    private Double latitude;

    private Double longitude;

}
