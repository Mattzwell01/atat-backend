package com.example.atat_backend.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record UmbralesRequest(
        @NotNull(message = "Falta el limite de advertencia")
        @DecimalMin(value = "0.0", message = "El limite de advertencia debe estar entre 0 y 45 grados")
        @DecimalMax(value = "45.0", message = "El limite de advertencia debe estar entre 0 y 45 grados")
        Double umbralAdvertencia,

        @NotNull(message = "Falta el limite critico")
        @DecimalMin(value = "0.0", message = "El limite critico debe estar entre 0 y 45 grados")
        @DecimalMax(value = "45.0", message = "El limite critico debe estar entre 0 y 45 grados")
        Double umbralCritico
) {
}
