package com.example.atat_backend.repository;

import com.example.atat_backend.model.Medicion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicionRepository extends JpaRepository<Medicion, String> {
    List<Medicion> findByGalponIdOrderByFechaMedicionDesc(String galponId);

    List<Medicion> findAllByOrderByFechaMedicionDesc();
}