package com.example.atat_backend.dto;

import com.example.atat_backend.model.Galpon;

import java.time.format.DateTimeFormatter;

public record GalponDto(
        String id,
        String nombre,
        String granja,
        String ubicacion,
        double latitud,
        double longitud,
        double temperatura,
        double humedad,
        double umbralAdvertencia,
        double umbralCritico,
        String estado,
        String fechaMedicion
) {
    public static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    public static GalponDto desde(Galpon galpon){
        return new GalponDto(
                galpon.getId(),
                galpon.getNombre(),
                galpon.getGranja(),
                galpon.getUbicacion(),
                galpon.getLatitud(),
                galpon.getLongitud(),
                galpon.getTemperatura(),
                galpon.getHumedad(),
                galpon.getUmbralAdvertencia(),
                galpon.getUmbralCritico(),
                estadoDe(galpon),
                galpon.getFechaMedicion().format(FORMATO)
        );
    }

    public static String estadoDe(Galpon galpon){
        if(galpon.getTemperatura() >= galpon.getUmbralCritico()){
            return "CRITICO";
        }
        if (galpon.getTemperatura() >= galpon.getUmbralAdvertencia()){
            return "ADVERTENCIA";
        }
        return "NORMAL";
    }
}