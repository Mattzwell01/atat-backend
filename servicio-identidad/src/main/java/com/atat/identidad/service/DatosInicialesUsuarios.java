package com.atat.identidad.service;

import com.atat.identidad.model.Rol;
import com.atat.identidad.model.Usuario;
import com.atat.identidad.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Crea un usuario de ejemplo por cada rol para poder demostrar los privilegios.
 */
@Component
public class DatosInicialesUsuarios implements CommandLineRunner {

    private static final Logger LOG = LoggerFactory.getLogger(DatosInicialesUsuarios.class);
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;

    public DatosInicialesUsuarios(UsuarioRepository usuarios, PasswordEncoder encoder) {
        this.usuarios = usuarios;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        if (usuarios.count() > 0) {
            return;
        }
        List<Semilla> semilla = List.of(
                new Semilla("Matias Alexis Contreras Droguett", "admin@atat.cl", "Admin123!", Rol.ADMINISTRADOR),
                new Semilla("Supervisora de turno", "supervisor@atat.cl", "Super123!", Rol.SUPERVISOR),
                new Semilla("Operario de campo", "operario@atat.cl", "Oper123!", Rol.OPERARIO),
                new Semilla("Jefatura de produccion", "jefatura@atat.cl", "Jefa123!", Rol.JEFATURA)
        );
        int indice = 0;
        for (Semilla datos : semilla) {
            Usuario usuario = new Usuario();
            usuario.setId("u" + (++indice) + String.format("%04d", (int) (Math.random() * 9000 + 1000)));
            usuario.setNombre(datos.nombre());
            usuario.setEmail(datos.email());
            usuario.setClave(encoder.encode(datos.clave()));
            usuario.setRol(datos.rol());
            usuario.setFechaRegistro(LocalDateTime.now().format(FORMATO));
            usuarios.save(usuario);
            LOG.info("Usuario de prueba creado: {} - {} (clave: {})", datos.email(), datos.rol().getEtiqueta(), datos.clave());
        }
    }

    private record Semilla(String nombre, String email, String clave, Rol rol) {
    }
}
