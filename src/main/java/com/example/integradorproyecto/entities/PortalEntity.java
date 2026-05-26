package com.example.integradorproyecto.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "portal")
public class PortalEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_portal")
    private Long idPortal;

    private String nombre;
    private String descripcion;
    private String logoUrl;

    @ManyToOne
    @JoinColumn(name = "id_pais")
    private PaisEntity pais;
}