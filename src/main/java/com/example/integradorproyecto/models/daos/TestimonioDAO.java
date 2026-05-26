package com.example.integradorproyecto.models.daos;

import com.example.integradorproyecto.entities.TestimonioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestimonioDAO extends JpaRepository<TestimonioEntity, Long> {
}