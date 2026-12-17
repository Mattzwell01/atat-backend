package com.example.atat_backend.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Datos de entrada para crear o actualizar un galpon.
 */
public record GalponRequest(
        @NotBlank(message = "Falta el nombre del galpon")
        String nombre,

        @NotBlank(message = "Falta la granja")
        String granja,

        @NotBlank(message = "Falta la ubicacion")
        String ubicacion,

        double latitud,
        double longitud,
        double temperatura,
        double humedad,

        @NotNull(message = "Falta el limite de advertencia")
        @DecimalMin(value = "0.0", message = "El limite de advertencia debe estar entre 0 y 45 grados")
        @DecimalMax(value = "45.0", message = "El limite de advertencia debe estar entre 0 y 45 grados")
        Double umbralAdvertencia,

        @NotNull(message = "Falta el limite critico")
        @DecimalMin(value = "0.0", message = "El limite critico debe estar entre 0 y 50 grados")
        @DecimalMax(value = "50.0", message = "El limite critico debe estar entre 0 y 50 grados")
        Double umbralCritico
) {
}
