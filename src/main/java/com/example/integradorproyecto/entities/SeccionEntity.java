package com.example.integradorproyecto.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;


@Data
@Entity
@Table(name = "seccion")
public class SeccionEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_seccion")
    private Long idSeccion;

    private String nombre;
    private String descripcion;
    private Integer orden;
    private String estado;

    @ManyToOne
    @JoinColumn(name = "id_portal")
    private PortalEntity portal;
}
