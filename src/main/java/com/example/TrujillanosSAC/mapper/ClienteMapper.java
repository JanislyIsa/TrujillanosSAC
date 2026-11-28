package com.example.TrujillanosSAC.mapper;

import com.example.TrujillanosSAC.dto.ClienteResponseDTO;
import com.example.TrujillanosSAC.model.Cliente;
import com.example.TrujillanosSAC.repository.UsuarioRepository;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {
    private final UsuarioRepository usuarioRepository;
    public ClienteMapper(UsuarioRepository usuarioRepository) { this.usuarioRepository = usuarioRepository; }
    public ClienteResponseDTO toResponse(Cliente cliente) {
        var p = cliente.getPersona();
        return new ClienteResponseDTO(p.getIdPersona(), p.getNombre(), p.getApellido(), p.getNumDoc(),
                cliente.getFechaRegistro(), usuarioRepository.existsByPersonaIdPersona(p.getIdPersona()));
    }
}
