package com.example.integradorproyecto.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;


@Data
@Entity
@Table(name = "solicitud_contacto")
public class SolicitudContactoEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_solicitud")
    private Long idSolicitud;

    private String nombre;
    private String email;
    private String telefono;
    private String finalidad;
    private LocalDate fechaCreacion;

    @ManyToOne
    @JoinColumn(name = "id_portal")
    private PortalEntity portal;
}