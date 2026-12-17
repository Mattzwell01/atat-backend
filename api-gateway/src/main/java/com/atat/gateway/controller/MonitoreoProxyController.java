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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Rutas del microservicio de monitoreo (galpones, mediciones y eventos).
 */
@RestController
public class MonitoreoProxyController {

    private final ProxyService proxy;

    public MonitoreoProxyController(ProxyService proxy) {
        this.proxy = proxy;
    }

    @GetMapping("/api/galpones")
    public ResponseEntity<String> listar(@RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("monitoreo", HttpMethod.GET, "/api/galpones", null, autorizacion);
    }

    @GetMapping("/api/galpones/{id}")
    public ResponseEntity<String> obtener(@PathVariable String id, @RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("monitoreo", HttpMethod.GET, "/api/galpones/" + id, null, autorizacion);
    }

    @GetMapping("/api/galpones/{id}/mediciones")
    public ResponseEntity<String> mediciones(@PathVariable String id, @RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("monitoreo", HttpMethod.GET, "/api/galpones/" + id + "/mediciones", null, autorizacion);
    }

    @GetMapping("/api/mediciones")
    public ResponseEntity<String> todasLasMediciones(@RequestHeader(value = "Authorization", required = false) String autorizacion,
                                                      @RequestParam(required = false) String limite) {
        String uri = limite == null ? "/api/mediciones" : "/api/mediciones?limite=" + limite;
        return proxy.enviar("monitoreo", HttpMethod.GET, uri, null, autorizacion);
    }

    @GetMapping("/api/mediciones/{galponId}")
    public ResponseEntity<String> medicionesDeGalpon(@PathVariable String galponId, @RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("monitoreo", HttpMethod.GET, "/api/mediciones/" + galponId, null, autorizacion);
    }

    @PostMapping("/api/galpones")
    public ResponseEntity<String> crear(@RequestHeader(value = "Authorization", required = false) String autorizacion, @RequestBody String cuerpo) {
        return proxy.enviar("monitoreo", HttpMethod.POST, "/api/galpones", cuerpo, autorizacion);
    }

    @PutMapping("/api/galpones/{id}")
    public ResponseEntity<String> actualizar(@PathVariable String id,
                                              @RequestHeader(value = "Authorization", required = false) String autorizacion,
                                              @RequestBody String cuerpo) {
        return proxy.enviar("monitoreo", HttpMethod.PUT, "/api/galpones/" + id, cuerpo, autorizacion);
    }

    @DeleteMapping("/api/galpones/{id}")
    public ResponseEntity<String> eliminar(@PathVariable String id, @RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("monitoreo", HttpMethod.DELETE, "/api/galpones/" + id, null, autorizacion);
    }

    @PutMapping("/api/galpones/{id}/umbrales")
    public ResponseEntity<String> umbrales(@PathVariable String id,
                                            @RequestHeader(value = "Authorization", required = false) String autorizacion,
                                            @RequestBody String cuerpo) {
        return proxy.enviar("monitoreo", HttpMethod.PUT, "/api/galpones/" + id + "/umbrales", cuerpo, autorizacion);
    }

    @GetMapping("/api/eventos")
    public ResponseEntity<String> listarEventos(@RequestHeader(value = "Authorization", required = false) String autorizacion,
                                                @RequestParam(required = false) String galponId) {
        String uri = galponId == null ? "/api/eventos" : "/api/eventos?galponId=" + galponId;
        return proxy.enviar("monitoreo", HttpMethod.GET, uri, null, autorizacion);
    }

    @GetMapping("/api/eventos/{id}")
    public ResponseEntity<String> obtenerEvento(@PathVariable String id, @RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("monitoreo", HttpMethod.GET, "/api/eventos/" + id, null, autorizacion);
    }

    @PostMapping("/api/eventos")
    public ResponseEntity<String> registrarEvento(@RequestHeader(value = "Authorization", required = false) String autorizacion, @RequestBody String cuerpo) {
        return proxy.enviar("monitoreo", HttpMethod.POST, "/api/eventos", cuerpo, autorizacion);
    }

    @DeleteMapping("/api/eventos/{id}")
    public ResponseEntity<String> eliminarEvento(@PathVariable String id, @RequestHeader(value = "Authorization", required = false) String autorizacion) {
        return proxy.enviar("monitoreo", HttpMethod.DELETE, "/api/eventos/" + id, null, autorizacion);
    }
}
