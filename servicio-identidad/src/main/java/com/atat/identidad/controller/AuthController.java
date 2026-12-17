package com.atat.identidad.controller;

import com.atat.identidad.dto.Respuestas;
import com.atat.identidad.dto.Solicitudes;
import com.atat.identidad.service.AuthService;
import com.atat.identidad.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService servicio;
    private final JwtService jwt;

    public AuthController(AuthService servicio, JwtService jwt) {
        this.servicio = servicio;
        this.jwt = jwt;
    }

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public Respuestas.UsuarioDto registrar(@Valid @RequestBody Solicitudes.Registro solicitud) {
        return servicio.registrar(solicitud);
    }

    @PostMapping("/login")
    public Respuestas.TokenResponse login(@Valid @RequestBody Solicitudes.Login solicitud) {
        return servicio.login(solicitud);
    }

    @PostMapping("/recuperacion")
    public Respuestas.RecuperacionResponse solicitarRecuperacion(
            @Valid @RequestBody Solicitudes.Recuperacion solicitud) {
        return servicio.solicitarRecuperacion(solicitud);
    }

    @PostMapping("/recuperacion/confirmar")
    public Respuestas.MensajeResponse confirmarRecuperacion(
            @Valid @RequestBody Solicitudes.ConfirmarRecuperacion solicitud) {
        servicio.confirmarRecuperacion(solicitud);
        return new Respuestas.MensajeResponse("Clave actualizada, ya puedes iniciar sesion");
    }

    @GetMapping("/perfil")
    public Respuestas.UsuarioDto perfil(@RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return servicio.usuario(usuarioId(autorizacion));
    }

    @PutMapping("/perfil")
    public Respuestas.UsuarioDto actualizarPerfil(
            @RequestHeader(value = "Authorization", required = false) String autorizacion,
            @Valid @RequestBody Solicitudes.ActualizarPerfil solicitud) {
        return servicio.actualizarPerfil(usuarioId(autorizacion), solicitud);
    }

    @PutMapping("/password")
    public Respuestas.MensajeResponse cambiarClave(
            @RequestHeader(value = "Authorization", required = false) String autorizacion,
            @Valid @RequestBody Solicitudes.CambiarClave solicitud) {
        servicio.cambiarClave(usuarioId(autorizacion), solicitud);
        return new Respuestas.MensajeResponse("Clave actualizada");
    }

    private String usuarioId(String autorizacion) {
        String token = token(autorizacion);
        return jwt.usuarioIdDe(token).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Sesion no valida"));
    }

    private String token(String autorizacion) {
        if (autorizacion == null || !autorizacion.startsWith("Bearer ")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Falta el token de sesion");
        }
        return autorizacion.substring(7);
    }
}
