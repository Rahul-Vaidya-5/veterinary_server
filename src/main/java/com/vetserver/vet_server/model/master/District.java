package com.vetserver.vet_server.model.master;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
public class District {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String districtName;

    @ManyToOne
    @JoinColumn(name = "sambhag_id", referencedColumnName = "id")
    private Sambhag sambhag;

    @OneToMany(mappedBy = "district")
    private List<Block> blocks;


}

