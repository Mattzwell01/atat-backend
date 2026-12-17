package com.atat.gateway.filtros;

import com.atat.gateway.config.JwtValidador;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.util.Optional;

/**
 * Control de acceso del gateway: valida el token y exige el rol adecuado segun la ruta.
 * - GET de galpones y mediciones: cualquier usuario autenticado
 * - POST/PUT/DELETE de galpones: ADMINISTRADOR
 * - PUT de umbrales: SUPERVISOR o ADMINISTRADOR
 * - POST de eventos: cualquier usuario autenticado (operario)
 * - DELETE de eventos y todo /api/usuarios: ADMINISTRADOR
 */
@Component
public class FiltroJwt implements HandlerInterceptor {

    private final JwtValidador jwt;

    public FiltroJwt(JwtValidador jwt) {
        this.jwt = jwt;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {
        String ruta = request.getRequestURI();
        String metodo = request.getMethod();

        if (ruta.startsWith("/api/auth/")) {
            return true;   // login, registro y recuperacion de clave son publicos
        }

        String token = token(request);
        if (token == null) {
            return responder(response, HttpServletResponse.SC_UNAUTHORIZED, "Falta el token de sesion");
        }
        Optional<String> rol = jwt.rolDe(token);
        if (rol.isEmpty()) {
            return responder(response, HttpServletResponse.SC_UNAUTHORIZED, "El token no es valido o expiro");
        }

        if (ruta.startsWith("/api/usuarios")) {
            return exigir(response, rol.get(), "ADMINISTRADOR");
        }

        if (esEscritura(metodo)) {
            if (ruta.startsWith("/api/galpones")) {
                if (ruta.endsWith("/umbrales")) {
                    return exigir(response, rol.get(), "SUPERVISOR", "ADMINISTRADOR");
                }
                return exigir(response, rol.get(), "ADMINISTRADOR");
            }
            if (ruta.startsWith("/api/eventos") && "DELETE".equals(metodo)) {
                return exigir(response, rol.get(), "ADMINISTRADOR");
            }
        }
        return true;
    }

    private boolean esEscritura(String metodo) {
        return "POST".equals(metodo) || "PUT".equals(metodo) || "DELETE".equals(metodo);
    }

    private boolean exigir(HttpServletResponse response, String rol, String... permitidos) throws IOException {
        for (String permitido : permitidos) {
            if (permitido.equals(rol)) {
                return true;
            }
        }
        return responder(response, HttpServletResponse.SC_FORBIDDEN,
                "Tu rol no tiene permiso para esta operacion");
    }

    private String token(HttpServletRequest request) {
        String autorizacion = request.getHeader("Authorization");
        if (autorizacion == null || !autorizacion.startsWith("Bearer ")) {
            return null;
        }
        return autorizacion.substring(7);
    }

    private boolean responder(HttpServletResponse response, int codigo, String mensaje) throws IOException {
        response.setStatus(codigo);
        response.setContentType("application/json");
        response.getWriter().write("{\"status\":" + codigo + ",\"error\":\"" + mensaje + "\"}");
        return false;
    }
}
