package com.vetserver.vet_server.model;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.vetserver.vet_server.model.master.District;
import com.vetserver.vet_server.model.master.Block;
import com.vetserver.vet_server.model.master.Sambhag;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

@Entity
@EntityListeners(AuditingEntityListener.class)

public class Clinic {
    // Getters and Setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clinicName;
    private String clinicPhone;

    // Address references
    @ManyToOne
    @JoinColumn(name = "sambhag_id", referencedColumnName = "id")
    private Sambhag sambhag;

    @ManyToOne
    @JoinColumn(name = "district_id", referencedColumnName = "id")
    private District district;

    @ManyToOne
    @JoinColumn(name = "block_id", referencedColumnName = "id")
    private Block block;
    private String state;
    private String pinCode;
    private String addressLine1;
    private String addressLine2;
    private String landmark;

    // Audit fields
    private String createIp;
    private String updateIp;
    private String createdBy;
    private String updatedBy;
    @CreatedDate
    private LocalDateTime createDate;
    @LastModifiedDate
    private LocalDateTime updateDate;

}