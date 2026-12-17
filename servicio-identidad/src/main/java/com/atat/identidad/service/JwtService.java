package com.atat.identidad.service;

import com.atat.identidad.model.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

/**
 * Firma y valida los tokens JWT que transportan la identidad y el rol del usuario.
 */
@Service
public class JwtService {

    private final Algorithm algoritmo;
    private final long horasValidez;

    public JwtService(@Value("${atat.jwt.secret}") String secreto,
                      @Value("${atat.jwt.horas-validez:8}") long horasValidez) {
        this.algoritmo = Algorithm.HMAC256(secreto);
        this.horasValidez = horasValidez;
    }

    public String generar(Usuario usuario) {
        Date ahora = new Date();
        Date expira = new Date(ahora.getTime() + horasValidez * 3_600_000L);
        return JWT.create()
                .withSubject(usuario.getId())
                .withClaim("email", usuario.getEmail())
                .withClaim("nombre", usuario.getNombre())
                .withClaim("rol", usuario.getRol().name())
                .withIssuedAt(ahora)
                .withExpiresAt(expira)
                .sign(algoritmo);
    }

    public Optional<String> usuarioIdDe(String token) {
        try {
            return Optional.of(JWT.require(algoritmo).build().verify(token).getSubject());
        } catch (Exception error) {
            return Optional.empty();
        }
    }

    public Optional<String> rolDe(String token) {
        try {
            return Optional.of(JWT.require(algoritmo).build().verify(token).getClaim("rol").asString());
        } catch (Exception error) {
            return Optional.empty();
        }
    }
}
