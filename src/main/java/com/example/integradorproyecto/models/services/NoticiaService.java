package com.example.integradorproyecto.models.services;

import com.example.integradorproyecto.entities.NoticiaEntity;


import java.util.List;

public interface NoticiaService {

    List<NoticiaEntity> findAll();

    NoticiaEntity findById(Long id);

    void save(NoticiaEntity noticia);

    void delete(Long id);

    List<NoticiaEntity> findByEstado(String estado);
}