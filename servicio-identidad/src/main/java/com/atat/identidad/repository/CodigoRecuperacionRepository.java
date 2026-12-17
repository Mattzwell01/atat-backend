package com.atat.identidad.repository;

import com.atat.identidad.model.CodigoRecuperacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CodigoRecuperacionRepository extends JpaRepository<CodigoRecuperacion, String> {
    Optional<CodigoRecuperacion> findFirstByEmailIgnoreCaseAndUsadoFalseOrderByExpiraEnDesc(String email);
}
