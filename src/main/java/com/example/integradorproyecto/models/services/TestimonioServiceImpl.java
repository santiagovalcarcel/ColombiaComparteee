package com.example.integradorproyecto.models.services;

import com.example.integradorproyecto.entities.TestimonioEntity;
import com.example.integradorproyecto.models.daos.TestimonioDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestimonioServiceImpl implements TestimonioService {

    @Autowired
    private TestimonioDAO dao;

    @Override
    public List<TestimonioEntity> findAll() {
        return dao.findAll();
    }

    @Override
    public TestimonioEntity findById(Long id) {
        return dao.findById(id).orElse(null);
    }

    @Override
    public void save(TestimonioEntity testimonio) {
        dao.save(testimonio);
    }

    @Override
    public void delete(Long id) {
        dao.deleteById(id);
    }
}