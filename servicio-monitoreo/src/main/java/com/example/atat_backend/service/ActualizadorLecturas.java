package com.example.atat_backend.service;

import com.example.atat_backend.model.Galpon;
import com.example.atat_backend.model.Medicion;
import com.example.atat_backend.repository.GalponRepository;
import com.example.atat_backend.repository.MedicionRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class ActualizadorLecturas {
    private final GalponRepository galponRepository;
    private final MedicionRepository medicionRepository;
    private final SimuladorLecturas lecturas;

    public ActualizadorLecturas(GalponRepository g, MedicionRepository m, SimuladorLecturas l){
        this.galponRepository = g; this.medicionRepository = m; this.lecturas = l;
    }

    @Scheduled(fixedRate = 5000)
    public void actualizar(){
        for (Galpon galpon : galponRepository.findAll()){
            lecturas.evolucionar(galpon);
            galponRepository.save(galpon);
            Medicion medicion = new Medicion();
            medicion.setId("m" + UUID.randomUUID());
            medicion.setGalponId(galpon.getId());
            medicion.setTemperatura(galpon.getTemperatura());
            medicion.setHumedad(galpon.getHumedad());
            medicion.setFechaMedicion(LocalDateTime.now());
            medicionRepository.save(medicion);
        }
    }
}