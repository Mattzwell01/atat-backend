package com.atat.identidad.dto;

import com.atat.identidad.model.Usuario;

/**
 * Respuestas de salida del servicio de identidad.
 */
public final class Respuestas {

    private Respuestas() {
    }

    public record UsuarioDto(
            String id,
            String email,
            String nombre,
            String rol,
            String etiquetaRol,
            String telefono,
            String fechaRegistro
    ) {
        public static UsuarioDto desde(Usuario usuario) {
            return new UsuarioDto(
                    usuario.getId(),
                    usuario.getEmail(),
                    usuario.getNombre(),
                    usuario.getRol().name(),
                    usuario.getRol().getEtiqueta(),
                    usuario.getTelefono(),
                    usuario.getFechaRegistro()
            );
        }
    }

    public record TokenResponse(
            String token,
            String rol,
            UsuarioDto usuario
    ) {
    }

    public record RecuperacionResponse(
            String mensaje,
            String codigo
    ) {
    }

    public record MensajeResponse(String mensaje) {
    }
}
