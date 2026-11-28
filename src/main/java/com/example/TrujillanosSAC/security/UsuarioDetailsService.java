package com.example.TrujillanosSAC.security;

import com.example.TrujillanosSAC.model.Rol;
import com.example.TrujillanosSAC.model.Usuario;
import com.example.TrujillanosSAC.repository.UsuarioRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsernameConRoles(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        List<SimpleGrantedAuthority> authorities = usuario.getRoles().stream()
                .map(Rol::getNombre)
                .map(this::normalizarRol)
                .map(SimpleGrantedAuthority::new)
                .toList();

        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .authorities(authorities)
                .build();
    }

    private String normalizarRol(String rol) {
        String nombre = rol.trim().toUpperCase();
        return nombre.startsWith("ROLE_") ? nombre : "ROLE_" + nombre;
    }
}
