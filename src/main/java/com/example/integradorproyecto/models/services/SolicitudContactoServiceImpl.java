package com.example.integradorproyecto.models.services;

import com.example.integradorproyecto.entities.SolicitudContactoEntity;
import com.example.integradorproyecto.models.daos.SolicitudContactoDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SolicitudContactoServiceImpl implements SolicitudContactoService {

    @Autowired
    private SolicitudContactoDAO dao;

    @Override
    public List<SolicitudContactoEntity> findAll() {
        return dao.findAll();
    }

    @Override
    public SolicitudContactoEntity findById(Long id) {
        return dao.findById(id).orElse(null);
    }

    @Override
    public void save(SolicitudContactoEntity contacto) {
        dao.save(contacto);
    }

    @Override
    public void delete(Long id) {
        dao.deleteById(id);
    }

    @Override
    public List<SolicitudContactoEntity> findByFinalidad(String finalidad) {
        return dao.findByFinalidad(finalidad);
    }
}