package com.example.atat_backend.dto;

import com.example.atat_backend.model.Evento;

public record EventoDto(
        String id,
        String galponId,
        String galponNombre,
        String tipo,
        String descripcion,
        String responsable,
        double temperatura,
        String fechaRegistro
) {
    public static EventoDto desde(Evento evento) {
        return new EventoDto(
                evento.getId(),
                evento.getGalponId(),
                evento.getGalponNombre(),
                evento.getTipo(),
                evento.getDescripcion(),
                evento.getResponsable(),
                evento.getTemperatura(),
                evento.getFechaRegistro()
        );
    }
}
