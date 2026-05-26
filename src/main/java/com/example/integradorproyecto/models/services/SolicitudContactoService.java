package com.example.integradorproyecto.models.services;

import com.example.integradorproyecto.entities.SolicitudContactoEntity;

import java.util.List;

public interface SolicitudContactoService {

    List<SolicitudContactoEntity> findAll();

    SolicitudContactoEntity findById(Long id);

    void save(SolicitudContactoEntity contacto);

    void delete(Long id);

    List<SolicitudContactoEntity> findByFinalidad(String finalidad);
}