package com.example.atat_backend.service;

import com.example.atat_backend.dto.GalponDto;
import com.example.atat_backend.dto.GalponRequest;
import com.example.atat_backend.dto.MedicionDto;
import com.example.atat_backend.model.Galpon;
import com.example.atat_backend.model.Medicion;
import com.example.atat_backend.repository.GalponRepository;
import com.example.atat_backend.repository.MedicionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class GalponService {

    private final MedicionRepository medicionRepository;
    private final GalponRepository galponRepository;
    private final SimuladorLecturas lecturas;

    public GalponService(GalponRepository galponRepository, MedicionRepository medicionRepository, SimuladorLecturas lecturas) {
        this.galponRepository = galponRepository;
        this.medicionRepository = medicionRepository;
        this.lecturas = lecturas;
    }

    public List<GalponDto> listar(){
        List<GalponDto> salida = new ArrayList<>();
        for (Galpon galpon : galponRepository.findAllByOrderByIdAsc()){
            salida.add(GalponDto.desde(galpon));
        }
        return salida;
    }

    public GalponDto obtener(String id) {
        return GalponDto.desde(buscar(id));
    }

    public List<MedicionDto> listarMediciones(String galponId) {
        buscar(galponId);
        List<MedicionDto> salida = new ArrayList<>();
        for (Medicion medicion : medicionRepository.findByGalponIdOrderByFechaMedicionDesc(galponId)){
            salida.add(MedicionDto.desde(medicion));
        }
        return salida;
    }

    public GalponDto crear(GalponRequest request) {
        Galpon galpon = new Galpon();
        aplicar(galpon, request);
        galpon.setId("g" + UUID.randomUUID().toString().substring(0, 8));
        galpon.setFechaMedicion(LocalDateTime.now());
        galponRepository.save(galpon);
        guardarMedicion(galpon);
        return GalponDto.desde(galpon);
    }

    public GalponDto actualizar(String id, GalponRequest request) {
        Galpon galpon = buscar(id);
        aplicar(galpon, request);
        galpon.setFechaMedicion(LocalDateTime.now());
        galponRepository.save(galpon);
        guardarMedicion(galpon);
        return GalponDto.desde(galpon);
    }

    public void eliminar(String id) {
        Galpon galpon = buscar(id);
        medicionRepository.deleteAll(medicionRepository.findByGalponIdOrderByFechaMedicionDesc(id));
        galponRepository.delete(galpon);
    }

    private void aplicar(Galpon galpon, GalponRequest request) {
        galpon.setNombre(request.nombre());
        galpon.setGranja(request.granja());
        galpon.setUbicacion(request.ubicacion());
        galpon.setLatitud(request.latitud());
        galpon.setLongitud(request.longitud());
        galpon.setTemperatura(request.temperatura());
        galpon.setHumedad(request.humedad());
        galpon.setUmbralAdvertencia(request.umbralAdvertencia());
        galpon.setUmbralCritico(request.umbralCritico());
    }

    private Galpon buscar(String id) {
        return galponRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Galpon no encontrado: " + id));
    }

    private void guardarMedicion(Galpon galpon){
        Medicion medicion = new Medicion();
        medicion.setId("m" + UUID.randomUUID());   // único por construcción
        medicion.setGalponId(galpon.getId());
        medicion.setTemperatura(galpon.getTemperatura());
        medicion.setHumedad(galpon.getHumedad());
        medicion.setFechaMedicion(galpon.getFechaMedicion()==null ? LocalDateTime.now() : galpon.getFechaMedicion());
        medicionRepository.save(medicion);
    }

    public GalponDto actualizarUmbrales(String id, Double advertencia, Double critico) {
        if (critico <= advertencia) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El limite critico debe ser mayor que el de advertencia");
        }
        Galpon galpon = buscar(id);
        galpon.setUmbralAdvertencia(advertencia);
        galpon.setUmbralCritico(critico);
        galponRepository.save(galpon);
        return GalponDto.desde(galpon);
    }
}
