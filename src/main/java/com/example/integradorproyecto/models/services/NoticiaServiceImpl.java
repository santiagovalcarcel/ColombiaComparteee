package com.example.integradorproyecto.models.services;

import com.example.integradorproyecto.entities.NoticiaEntity;
import com.example.integradorproyecto.models.daos.NoticiaDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticiaServiceImpl implements NoticiaService {

    @Autowired
    private NoticiaDAO dao;

    @Override
    public List<NoticiaEntity> findAll() {
        return dao.findAll();
    }

    @Override
    public NoticiaEntity findById(Long id) {
        return dao.findById(id).orElse(null);
    }

    @Override
    public void save(NoticiaEntity noticia) {
        dao.save(noticia);
    }

    @Override
    public void delete(Long id) {
        dao.deleteById(id);
    }

    @Override
    public List<NoticiaEntity> findByEstado(String estado) {
        return dao.findByEstado(estado);
    }
}