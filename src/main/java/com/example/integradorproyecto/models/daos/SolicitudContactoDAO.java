package com.example.integradorproyecto.models.daos;

import com.example.integradorproyecto.entities.SolicitudContactoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitudContactoDAO extends JpaRepository<SolicitudContactoEntity, Long> {

    // filtro por finalidad (lo pide el PDF)
    List<SolicitudContactoEntity> findByFinalidad(String finalidad);
}