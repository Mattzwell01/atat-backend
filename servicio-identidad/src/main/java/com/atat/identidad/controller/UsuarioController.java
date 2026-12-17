package com.atat.identidad.controller;

import com.atat.identidad.dto.Respuestas;
import com.atat.identidad.dto.Solicitudes;
import com.atat.identidad.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Gestion de usuarios: solo el rol ADMINISTRADOR puede usar estos endpoints.
 * La restriccion se aplica en el API Gateway.
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final AuthService servicio;

    public UsuarioController(AuthService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Respuestas.UsuarioDto> listar() {
        return servicio.listarUsuarios();
    }

    @GetMapping("/{id}")
    public Respuestas.UsuarioDto obtener(@PathVariable String id) {
        return servicio.usuario(id);
    }

    @PutMapping("/{id}/rol")
    public Respuestas.UsuarioDto cambiarRol(@PathVariable String id,
                                             @Valid @RequestBody Solicitudes.CambioRol solicitud) {
        return servicio.cambiarRol(id, solicitud.rol());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String id) {
        servicio.eliminarUsuario(id);
    }
}
