package com.atat.identidad.dto;

import com.atat.identidad.model.Rol;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Solicitudes de entrada del servicio de identidad.
 */
public final class Solicitudes {

    private Solicitudes() {
    }

    public record Registro(
            @NotBlank(message = "Falta el correo")
            @Email(message = "El correo no tiene un formato valido")
            String email,

            @NotBlank(message = "Falta el nombre")
            @Size(min = 3, message = "El nombre debe tener al menos 3 caracteres")
            String nombre,

            @NotBlank(message = "Falta la clave")
            @Size(min = 8, message = "La clave debe tener al menos 8 caracteres")
            String clave
    ) {
    }

    public record Login(
            @NotBlank(message = "Falta el correo") String email,
            @NotBlank(message = "Falta la clave") String clave
    ) {
    }

    public record Recuperacion(
            @NotBlank(message = "Falta el correo")
            @Email(message = "El correo no tiene un formato valido")
            String email
    ) {
    }

    public record ConfirmarRecuperacion(
            @NotBlank(message = "Falta el correo") String email,
            @NotBlank(message = "Falta el codigo") String codigo,
            @NotBlank(message = "Falta la nueva clave")
            @Size(min = 8, message = "La clave debe tener al menos 8 caracteres")
            String nuevaClave
    ) {
    }

    public record ActualizarPerfil(
            @NotBlank(message = "Falta el nombre")
            @Size(min = 3, message = "El nombre debe tener al menos 3 caracteres")
            String nombre,
            String telefono
    ) {
    }

    public record CambiarClave(
            @NotBlank(message = "Falta la clave actual") String claveActual,
            @NotBlank(message = "Falta la nueva clave")
            @Size(min = 8, message = "La clave debe tener al menos 8 caracteres")
            String claveNueva
    ) {
    }

    public record CambioRol(
            @NotNull(message = "Falta el rol") Rol rol
    ) {
    }
}
