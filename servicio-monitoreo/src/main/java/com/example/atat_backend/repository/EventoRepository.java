package com.example.atat_backend.repository;

import com.example.atat_backend.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, String> {
    List<Evento> findAllByOrderByFechaRegistroDesc();

    List<Evento> findByGalponIdOrderByFechaRegistroDesc(String galponId);
}
