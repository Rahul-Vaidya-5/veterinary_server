package com.vetserver.vet_server.model.master;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
public class Sambhag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sambhagName;
    private String state;

    @OneToMany(mappedBy = "sambhag")
    private List<District> districts;

}