package com.example.atat_backend.service;

import com.example.atat_backend.dto.MedicionDto;
import com.example.atat_backend.model.Medicion;
import com.example.atat_backend.repository.MedicionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MedicionService {

    private final MedicionRepository repository;

    public MedicionService(MedicionRepository repository) {
        this.repository = repository;
    }

    public List<MedicionDto> listarTodas(int limite) {
        List<MedicionDto> salida = new ArrayList<>();
        for (Medicion medicion : repository.findAllByOrderByFechaMedicionDesc()) {
            if (salida.size() >= limite) {
                break;
            }
            salida.add(MedicionDto.desde(medicion));
        }
        return salida;
    }

    public List<MedicionDto> listarPorGalpon(String galponId) {
        List<MedicionDto> salida = new ArrayList<>();
        for (Medicion medicion : repository.findByGalponIdOrderByFechaMedicionDesc(galponId)) {
            salida.add(MedicionDto.desde(medicion));
        }
        return salida;
    }
}
