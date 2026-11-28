package com.example.TrujillanosSAC.service.impl;

import com.example.TrujillanosSAC.service.service.AuthService;
import com.example.TrujillanosSAC.security.JwtService;
import com.example.TrujillanosSAC.security.AccesoPorCargo;
import com.example.TrujillanosSAC.security.AccesoPorCargo.Modulo;
import com.example.TrujillanosSAC.security.PermisosPorRol;

import com.example.TrujillanosSAC.model.Persona;
import com.example.TrujillanosSAC.model.Cliente;
import com.example.TrujillanosSAC.repository.ClienteRepository;
import com.example.TrujillanosSAC.repository.EmpleadoRepository;
import com.example.TrujillanosSAC.repository.UsuarioRepository;
import com.example.TrujillanosSAC.dto.LoginRequestDTO;
import com.example.TrujillanosSAC.dto.LoginResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);
    private static final String PREFIJO_ROL = "ROLE_";

    private final AuthenticationProvider authenticationProvider;
    private final JwtService jwtService;
    private final UsuarioRepository usuarios;
    private final ClienteRepository clientes;
    private final EmpleadoRepository empleados;

    public AuthServiceImpl(AuthenticationProvider authenticationProvider, JwtService jwtService,
                           UsuarioRepository usuarios, ClienteRepository clientes,
                           EmpleadoRepository empleados) {
        this.authenticationProvider = authenticationProvider;
        this.jwtService = jwtService;
        this.usuarios = usuarios;
        this.clientes = clientes;
        this.empleados = empleados;
    }

    // Sin @Transactional: la consulta de la persona ya trae todo con "join fetch", y así una clave incorrecta
    // (excepción) no marca para deshacer una transacción ajena.
    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        String username = request.username().trim();
        // El mismo AuthenticationProvider (UsuarioDetailsService + BCrypt) que usa el resto del sistema.
        Authentication autenticacion = authenticationProvider.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(username, request.password()));

        List<String> roles = autenticacion.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(a -> a.startsWith(PREFIJO_ROL))
                .map(a -> a.substring(PREFIJO_ROL.length()))
                .sorted()
                .toList();
        String nombreUsuario = autenticacion.getName();
        var usuario = usuarios.findByUsernameConRolesYPersona(nombreUsuario);
        String nombreCompleto = usuario.map(u -> nombreCompleto(u.getPersona())).orElse(nombreUsuario);
        // El correo vive en el perfil de cliente; el frontend lo usa para el cobro sin volver a pedirlo.
        String correo = usuario.flatMap(u -> clientes.findById(u.getPersona().getIdPersona()))
                .map(Cliente::getCorreo)
                .orElse(null);

        String numeroDocumento = usuario.map(u -> u.getPersona()).map(Persona::getNumDoc).orElse(null);

        // Empleados: su cargo (tabla CARGOS) decide a qué módulos del panel puede entrar.
        boolean empleado = roles.contains("EMPLEADO");
        String cargo = empleado
                ? usuario.flatMap(u -> empleados.findByIdPersonaConCargo(u.getPersona().getIdPersona()))
                        .map(e -> vacioANull(e.getCargo().getNombre()))
                        .orElse(null)
                : null;
        boolean inventario = AccesoPorCargo.puedeAcceder(cargo, Modulo.INVENTARIO);
        boolean compras = AccesoPorCargo.puedeAcceder(cargo, Modulo.COMPRAS);

        log.info("Inicio de sesión correcto: usuario={} roles={}", nombreUsuario, roles);
        return new LoginResponseDTO(
                jwtService.generarToken(nombreUsuario, roles),
                "Bearer",
                jwtService.getExpiracionSegundos(),
                nombreUsuario,
                nombreCompleto,
                correo,
                numeroDocumento,
                roles,
                PermisosPorRol.permisos(roles),
                cargo,
                inventario,
                compras);
    }

    private static String vacioANull(String texto) {
        return texto == null || texto.isBlank() ? null : texto;
    }

    private static String nombreCompleto(Persona persona) {
        return persona == null ? "" : (persona.getNombre() + " " + persona.getApellido()).trim();
    }
}
