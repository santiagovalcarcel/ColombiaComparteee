package com.example.integradorproyecto.models.daos;

import com.example.integradorproyecto.entities.NoticiaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoticiaDAO extends JpaRepository<NoticiaEntity, Long> {

    // filtrar por estado (Borrador / Publicado)
    List<NoticiaEntity> findByEstado(String estado);
}