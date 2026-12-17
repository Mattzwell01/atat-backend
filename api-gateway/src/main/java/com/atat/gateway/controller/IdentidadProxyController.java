package com.atat.gateway.controller;

import com.atat.gateway.service.ProxyService;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

/**
 * Rutas del microservicio de identidad (autenticacion y usuarios).
 */
@RestController
public class IdentidadProxyController {

    private final ProxyService proxy;

    public IdentidadProxyController(ProxyService proxy) {
        this.proxy = proxy;
    }

    @PostMapping("/api/auth/registro")
    public ResponseEntity<String> registro(@RequestHeader(value = "Authorization", required = false) String autorizacion, @RequestBody String cuerpo) {
        return proxy.enviar("identidad", HttpMethod.POST, "/api/auth/registro", cuerpo, autorizacion);
    }

    @PostMapping("/api/auth/login")
    public ResponseEntity<String> login(@RequestHeader(value = "Authorization", required = false) String autorizacion, @RequestBody String cuerpo) {
        return proxy.enviar("identidad", HttpMethod.POST, "/api/auth/login", cuerpo, autorizacion);
    }

    @PostMapping("/api/auth/recuperacion")
    public ResponseEntity<String> recuperacion(@RequestHeader(value = "Authorization", required = false) String autorizacion, @RequestBody String cuerpo) {
        return proxy.enviar("identidad", HttpMethod.POST, "/api/auth/recuperacion", cuerpo, autorizacion);
    }

    @PostMapping("/api/auth/recuperacion/confirmar")
    public ResponseEntity<String> confirmarRecuperacion(@RequestHeader(value = "Authorization", required = false) String autorizacion,
                                                         @RequestBody String cuerpo) {
        return proxy.enviar("identidad", HttpMethod.POST, "/api/auth/recuperacion/confirmar", cuerpo, autorizacion);
    }

    @GetMapping("/api/auth/perfil")
    public ResponseEntity<String> perfil(@RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("identidad", HttpMethod.GET, "/api/auth/perfil", null, autorizacion);
    }

    @PutMapping("/api/auth/perfil")
    public ResponseEntity<String> actualizarPerfil(@RequestHeader(value = "Authorization", required = false) String autorizacion,
                                                    @RequestBody String cuerpo) {
        return proxy.enviar("identidad", HttpMethod.PUT, "/api/auth/perfil", cuerpo, autorizacion);
    }

    @PutMapping("/api/auth/password")
    public ResponseEntity<String> cambiarClave(@RequestHeader(value = "Authorization", required = false) String autorizacion, @RequestBody String cuerpo) {
        return proxy.enviar("identidad", HttpMethod.PUT, "/api/auth/password", cuerpo, autorizacion);
    }

    @GetMapping("/api/usuarios")
    public ResponseEntity<String> listarUsuarios(@RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("identidad", HttpMethod.GET, "/api/usuarios", null, autorizacion);
    }

    @GetMapping("/api/usuarios/{id}")
    public ResponseEntity<String> obtenerUsuario(@PathVariable String id, @RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("identidad", HttpMethod.GET, "/api/usuarios/" + id, null, autorizacion);
    }

    @PutMapping("/api/usuarios/{id}/rol")
    public ResponseEntity<String> cambiarRol(@PathVariable String id,
                                              @RequestHeader(value = "Authorization", required = false) String autorizacion,
                                              @RequestBody String cuerpo) {
        return proxy.enviar("identidad", HttpMethod.PUT, "/api/usuarios/" + id + "/rol", cuerpo, autorizacion);
    }

    @DeleteMapping("/api/usuarios/{id}")
    public ResponseEntity<String> eliminarUsuario(@PathVariable String id, @RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("identidad", HttpMethod.DELETE, "/api/usuarios/" + id, null, autorizacion);
    }
}
