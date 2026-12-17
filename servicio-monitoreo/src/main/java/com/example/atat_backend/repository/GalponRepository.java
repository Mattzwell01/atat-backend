package com.example.atat_backend.repository;

import com.example.atat_backend.model.Galpon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GalponRepository extends JpaRepository<Galpon, String> {
    List<Galpon> findAllByOrderByIdAsc();
}