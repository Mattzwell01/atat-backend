package com.example.atat_backend.service;

import com.example.atat_backend.dto.EventoDto;
import com.example.atat_backend.dto.EventoRequest;
import com.example.atat_backend.model.Evento;
import com.example.atat_backend.model.Galpon;
import com.example.atat_backend.repository.EventoRepository;
import com.example.atat_backend.repository.GalponRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class EventoService {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    private final EventoRepository eventoRepository;
    private final GalponRepository galponRepository;

    public EventoService(EventoRepository eventoRepository, GalponRepository galponRepository) {
        this.eventoRepository = eventoRepository;
        this.galponRepository = galponRepository;
    }

    public List<EventoDto> listar(String galponId) {
        List<Evento> origen = (galponId == null || galponId.isBlank())
                ? eventoRepository.findAllByOrderByFechaRegistroDesc()
                : eventoRepository.findByGalponIdOrderByFechaRegistroDesc(galponId);
        List<EventoDto> salida = new ArrayList<>();
        for (Evento evento : origen) {
            salida.add(EventoDto.desde(evento));
        }
        return salida;
    }

    public EventoDto obtener(String id) {
        Evento evento = eventoRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado: " + id));
        return EventoDto.desde(evento);
    }

    public EventoDto registrar(EventoRequest request) {
        Galpon galpon = galponRepository.findById(request.galponId()).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Galpon no encontrado: " + request.galponId()));
        Evento evento = new Evento();
        evento.setId("e" + UUID.randomUUID());
        evento.setGalponId(galpon.getId());
        evento.setGalponNombre(galpon.getNombre());
        evento.setTipo(request.tipo());
        evento.setDescripcion(request.descripcion());
        evento.setResponsable(request.responsable());
        evento.setTemperatura(request.temperatura() == null ? galpon.getTemperatura() : request.temperatura());
        evento.setFechaRegistro(LocalDateTime.now().format(FORMATO));
        eventoRepository.save(evento);
        return EventoDto.desde(evento);
    }

    public void eliminar(String id) {
        if (!eventoRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado: " + id);
        }
        eventoRepository.deleteById(id);
    }
}
