package com.example.atat_backend.service;

import com.example.atat_backend.model.Galpon;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Component
public class SimuladorLecturas {

    private static final double TEMPERATURA_MINIMA = 18.0;
    private static final double TEMPERATURA_MAXIMA = 39.0;

    private final Random aleatorio = new Random();

    static class Catalogo{
        final String id;
        final String nombre;
        final String granja;
        final String ubicacion;
        final double latitud;
        final double longitud;
        final double temperaturaBase;
        final double tendencia;
        final double humedadBase;

        Catalogo(String id, String nombre, String granja, String ubicacion, double latitud, double longitud, double temperaturaBase, double tendencia, double humedadBase) {
            this.id = id;
            this.nombre = nombre;
            this.granja = granja;
            this.ubicacion = ubicacion;
            this.latitud = latitud;
            this.longitud = longitud;
            this.temperaturaBase = temperaturaBase;
            this.tendencia = tendencia;
            this.humedadBase = humedadBase;
        }

        public String getId() {
            return id;
        }
    }

    private final List<Catalogo> catalogos = List.of(
            new Catalogo("g1", "Galpon A - Pollos broiler", "Granja Melipilla Norte", "Sector poniente", -33.3620, -71.2140, 27.0, -0.2, 58.0),
            new Catalogo("g2", "Galpon B - Pavos", "Granja Melipilla Norte", "Sector oriente", -33.3635, -71.2105, 26.5, -0.1, 55.0),
            new Catalogo("g3", "Galpon C - Reproductoras", "Granja El Cobre", "Sector poniente", -33.3580, -71.2010, 29.0, 0.9, 61.0),
            new Catalogo("g4", "Galpon D - Crias", "Granja El Cobre", "Sector oriente", -33.3565, -71.1980, 25.5, -0.2, 52.0),
            new Catalogo("g5", "Galpon E - Engorde", "Granja San Pedro", "Planta sur", -33.3700, -71.2200, 28.5, 0.4, 64.0),
            new Catalogo("g6", "Galpon F - Almacen climatizado", "Granja San Pedro", "Planta norte", -33.3685, -71.2165, 22.0, -0.1, 48.0)
    );

    public List<Catalogo> catalogos(){
        return catalogos;
    }

    public void evolucionar(Galpon galpon){
        Catalogo catalogo = catalogoDe(galpon.getId());
        double temperatura;
        if (galpon.getFechaMedicion()==null){
            temperatura=catalogo.temperaturaBase+aleatorio.nextDouble(-0.8,0.8);
        }else{
            temperatura=galpon.getTemperatura()+catalogo.tendencia+aleatorio.nextDouble(-0.4,0.4);
        }

        temperatura = Math.clamp(temperatura, TEMPERATURA_MINIMA, TEMPERATURA_MAXIMA);
        galpon.setTemperatura(temperatura);
        galpon.setHumedad(catalogo.humedadBase+aleatorio.nextDouble(-3.0,3.0));
        galpon.setFechaMedicion(LocalDateTime.now());
    }

    private Catalogo catalogoDe(String id){
        for (Catalogo catalogo : catalogos){
            if(catalogo.getId().equals(id)){
                return catalogo;
            }
        }
        throw new IllegalArgumentException("Galpon desconocido "+id);
    }
}