package com.atat.gateway.service;

import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClient;

/**
 * Reenvia las peticiones al microservicio correspondiente y devuelve su respuesta tal cual.
 */
@Service
public class ProxyService {

    private final RestClient clienteMonitoreo;
    private final RestClient clienteIdentidad;

    public ProxyService(RestClient clienteMonitoreo, RestClient clienteIdentidad) {
        this.clienteMonitoreo = clienteMonitoreo;
        this.clienteIdentidad = clienteIdentidad;
    }

    public ResponseEntity<String> enviar(String destino,
                                          HttpMethod metodo,
                                          String uri,
                                          Object cuerpo,
                                          String autorizacion) {
        RestClient cliente = "identidad".equals(destino) ? clienteIdentidad : clienteMonitoreo;
        try {
            RestClient.RequestBodySpec peticion = cliente.method(metodo).uri(uri);
            if (autorizacion != null && !autorizacion.isBlank()) {
                peticion.header("Authorization", autorizacion);
            }
            if (cuerpo != null) {
                peticion.contentType(MediaType.APPLICATION_JSON);
                peticion.body(cuerpo);
            }
            return peticion.retrieve().toEntity(String.class);
        } catch (HttpStatusCodeException error) {
            return ResponseEntity.status(error.getStatusCode())
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(error.getResponseBodyAsString());
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body("{\"status\":502,\"error\":\"Microservicio no disponible: " + error.getMessage() + "\"}");
        }
    }
}
