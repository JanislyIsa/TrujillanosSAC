package com.example.TrujillanosSAC.mapper;

import com.example.TrujillanosSAC.dto.UsuarioResponseDTO;
import com.example.TrujillanosSAC.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {
    public UsuarioResponseDTO toResponse(Usuario usuario) {
        var persona = usuario.getPersona();
        return new UsuarioResponseDTO(usuario.getIdUsuario(), usuario.getUsername(), persona.getIdPersona(),
                persona.getNombre() + " " + persona.getApellido(),
                usuario.getRoles().stream().map(r -> r.getNombre()).sorted().toList());
    }
}
