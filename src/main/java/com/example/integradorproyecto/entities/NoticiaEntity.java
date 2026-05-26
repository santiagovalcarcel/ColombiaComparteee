package com.example.integradorproyecto.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;


@Data
@Entity
@Table(name = "noticia")
public class NoticiaEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_noticia")
    private Long idNoticia;

    private String titulo;
    private String resumen;

    @Column(columnDefinition = "TEXT")
    private String contenido;

    private String imagenUrl;
    private LocalDate fechaPublicacion;
    private String estado;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private UserEntity usuario;

    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private CategoriaEntity categoria;
}