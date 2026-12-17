package com.example.atat_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EventoRequest(
        @NotBlank(message = "Falta el galpon")
        String galponId,

        @NotBlank(message = "Falta el tipo de accion")
        String tipo,

        @NotBlank(message = "Falta la descripcion")
        @Size(min = 10, message = "La descripcion debe tener al menos 10 caracteres")
        String descripcion,

        @NotBlank(message = "Falta el responsable")
        @Size(min = 3, message = "El responsable debe tener al menos 3 caracteres")
        String responsable,

        Double temperatura
) {
}
