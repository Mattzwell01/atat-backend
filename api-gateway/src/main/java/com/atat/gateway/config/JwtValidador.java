package com.atat.gateway.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Valida el token JWT usando el mismo secreto que el servicio de identidad.
 */
@Component
public class JwtValidador {

    private final Algorithm algoritmo;

    public JwtValidador(@Value("${atat.jwt.secret}") String secreto) {
        this.algoritmo = Algorithm.HMAC256(secreto);
    }

    public Optional<String> rolDe(String token) {
        try {
            return Optional.of(JWT.require(algoritmo).build().verify(token).getClaim("rol").asString());
        } catch (Exception error) {
            return Optional.empty();
        }
    }
}
