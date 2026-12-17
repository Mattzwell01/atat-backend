package com.atat.identidad.service;

import com.atat.identidad.dto.Respuestas;
import com.atat.identidad.dto.Solicitudes;
import com.atat.identidad.model.CodigoRecuperacion;
import com.atat.identidad.model.Rol;
import com.atat.identidad.model.Usuario;
import com.atat.identidad.repository.CodigoRecuperacionRepository;
import com.atat.identidad.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Reglas de negocio de identidad: registro, login, perfil y recuperacion de clave.
 */
@Service
public class AuthService {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private static final SecureRandom ALEATORIO = new SecureRandom();

    private final UsuarioRepository usuarios;
    private final CodigoRecuperacionRepository codigos;
    private final PasswordEncoder encoder;
    private final JwtService jwt;
    private final int minutosRecuperacion;

    public AuthService(UsuarioRepository usuarios,
                       CodigoRecuperacionRepository codigos,
                       PasswordEncoder encoder,
                       JwtService jwt,
                       @Value("${atat.recuperacion.minutos:15}") int minutosRecuperacion) {
        this.usuarios = usuarios;
        this.codigos = codigos;
        this.encoder = encoder;
        this.jwt = jwt;
        this.minutosRecuperacion = minutosRecuperacion;
    }

    public Respuestas.UsuarioDto registrar(Solicitudes.Registro solicitud) {
        String email = solicitud.email().trim().toLowerCase();
        if (usuarios.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ese correo ya esta registrado");
        }
        Usuario usuario = new Usuario();
        usuario.setId("u" + UUID.randomUUID().toString().substring(0, 8));
        usuario.setEmail(email);
        usuario.setNombre(solicitud.nombre().trim());
        usuario.setClave(encoder.encode(solicitud.clave()));
        usuario.setRol(Rol.OPERARIO);
        usuario.setFechaRegistro(LocalDateTime.now().format(FORMATO));
        usuarios.save(usuario);
        return Respuestas.UsuarioDto.desde(usuario);
    }

    public Respuestas.TokenResponse login(Solicitudes.Login solicitud) {
        Usuario usuario = usuarios.findByEmailIgnoreCase(solicitud.email().trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Credenciales incorrectas"));
        if (!encoder.matches(solicitud.clave(), usuario.getClave())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }
        return new Respuestas.TokenResponse(
                jwt.generar(usuario),
                usuario.getRol().name(),
                Respuestas.UsuarioDto.desde(usuario)
        );
    }

    public List<Respuestas.UsuarioDto> listarUsuarios() {
        List<Respuestas.UsuarioDto> salida = new ArrayList<>();
        for (Usuario usuario : usuarios.findAll()) {
            salida.add(Respuestas.UsuarioDto.desde(usuario));
        }
        return salida;
    }

    public Respuestas.UsuarioDto usuario(String id) {
        return Respuestas.UsuarioDto.desde(buscar(id));
    }

    public Respuestas.UsuarioDto actualizarPerfil(String id, Solicitudes.ActualizarPerfil solicitud) {
        Usuario usuario = buscar(id);
        usuario.setNombre(solicitud.nombre().trim());
        usuario.setTelefono(solicitud.telefono());
        usuarios.save(usuario);
        return Respuestas.UsuarioDto.desde(usuario);
    }

    public Respuestas.UsuarioDto cambiarRol(String id, Rol rol) {
        Usuario usuario = buscar(id);
        usuario.setRol(rol);
        usuarios.save(usuario);
        return Respuestas.UsuarioDto.desde(usuario);
    }

    public void eliminarUsuario(String id) {
        buscar(id);
        usuarios.deleteById(id);
    }

    public void cambiarClave(String id, Solicitudes.CambiarClave solicitud) {
        Usuario usuario = buscar(id);
        if (!encoder.matches(solicitud.claveActual(), usuario.getClave())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "La clave actual no es correcta");
        }
        usuario.setClave(encoder.encode(solicitud.claveNueva()));
        usuarios.save(usuario);
    }

    /**
     * Genera el codigo de recuperacion. En un ambiente productivo se envia por correo;
     * en el proyecto academico se devuelve en la respuesta para poder demostrar el flujo.
     */
    public Respuestas.RecuperacionResponse solicitarRecuperacion(Solicitudes.Recuperacion solicitud) {
        Usuario usuario = usuarios.findByEmailIgnoreCase(solicitud.email().trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe un usuario registrado con ese correo"));
        String codigo = String.format("%06d", ALEATORIO.nextInt(1_000_000));
        CodigoRecuperacion registro = new CodigoRecuperacion();
        registro.setId("c" + UUID.randomUUID().toString().substring(0, 8));
        registro.setEmail(usuario.getEmail());
        registro.setCodigo(codigo);
        registro.setExpiraEn(LocalDateTime.now().plusMinutes(minutosRecuperacion).format(FORMATO));
        registro.setUsado(false);
        codigos.save(registro);
        return new Respuestas.RecuperacionResponse(
                "Se genero un codigo de recuperacion. En produccion se envia al correo " + usuario.getEmail(),
                codigo
        );
    }

    public void confirmarRecuperacion(Solicitudes.ConfirmarRecuperacion solicitud) {
        Usuario usuario = usuarios.findByEmailIgnoreCase(solicitud.email().trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe un usuario registrado con ese correo"));
        CodigoRecuperacion registro = codigos
                .findFirstByEmailIgnoreCaseAndUsadoFalseOrderByExpiraEnDesc(usuario.getEmail())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "No hay un codigo de recuperacion vigente"));
        if (!registro.getCodigo().equals(solicitud.codigo().trim())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El codigo no es correcto");
        }
        if (LocalDateTime.now().isAfter(LocalDateTime.parse(registro.getExpiraEn()))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El codigo expiro, solicita uno nuevo");
        }
        usuario.setClave(encoder.encode(solicitud.nuevaClave()));
        usuarios.save(usuario);
        registro.setUsado(true);
        codigos.save(registro);
    }

    private Usuario buscar(String id) {
        return usuarios.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado: " + id));
    }
}
