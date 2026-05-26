package com.example.integradorproyecto.entities;

import jakarta.persistence.*;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import java.time.LocalDate;



@Data
@Entity
@Table(name = "usuario")
public class UserEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    @NotBlank
    private String nombre;

    @NotBlank
    private String email;

    @NotBlank
    private String contrasenia;

    private String estado;

    @ManyToOne
    @JoinColumn(name = "id_rol")
    private RoleEntity rol;
}
