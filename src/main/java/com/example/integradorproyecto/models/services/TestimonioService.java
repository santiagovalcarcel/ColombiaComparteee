package com.example.integradorproyecto.models.services;

import com.example.integradorproyecto.entities.TestimonioEntity;

import java.util.List;

public interface TestimonioService {

    List<TestimonioEntity> findAll();

    TestimonioEntity findById(Long id);

    void save(TestimonioEntity testimonio);

    void delete(Long id);
}