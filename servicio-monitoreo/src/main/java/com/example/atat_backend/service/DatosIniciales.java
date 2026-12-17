package com.example.atat_backend.service;

import com.example.atat_backend.model.Galpon;
import com.example.atat_backend.repository.GalponRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatosIniciales implements CommandLineRunner {

    private final GalponRepository repository;
    private final SimuladorLecturas lecturas;

    public DatosIniciales(GalponRepository repository, SimuladorLecturas lecturas) {
        this.repository = repository;
        this.lecturas = lecturas;
    }

    @Override
    public void run(String... args){
        if (repository.count() > 0){
            return;
        }
        for (SimuladorLecturas.Catalogo catalogo : lecturas.catalogos()){
            Galpon galpon = new Galpon();
            galpon.setId(catalogo.id);
            galpon.setNombre(catalogo.nombre);
            galpon.setGranja(catalogo.granja);
            galpon.setUbicacion(catalogo.ubicacion);
            galpon.setLatitud(catalogo.latitud);
            galpon.setLongitud(catalogo.longitud);
            galpon.setTemperatura(catalogo.temperaturaBase);
            galpon.setHumedad(catalogo.humedadBase);
            galpon.setUmbralAdvertencia(30.0);
            galpon.setUmbralCritico(33.0);
            repository.save(galpon);
        }
    }
}