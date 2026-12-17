package com.example.atat_backend.dto;

import com.example.atat_backend.model.Medicion;

public record MedicionDto(
        String id,
        String galponId,
        double temperatura,
        double humedad,
        String fechaMedicion
) {
    public static MedicionDto desde(Medicion medicion) {
        return new MedicionDto(
                medicion.getId(),
                medicion.getGalponId(),
                medicion.getTemperatura(),
                medicion.getHumedad(),
                medicion.getFechaMedicion() == null
                        ? null
                        : medicion.getFechaMedicion().format(GalponDto.FORMATO)
        );
    }
}
