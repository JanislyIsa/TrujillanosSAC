package com.example.TrujillanosSAC.mapper;

import com.example.TrujillanosSAC.dto.ProveedorResponseDTO;
import com.example.TrujillanosSAC.model.Proveedor;
import com.example.TrujillanosSAC.repository.UsuarioRepository;
import org.springframework.stereotype.Component;

@Component
public class ProveedorMapper {
    private final UsuarioRepository usuarioRepository;
    public ProveedorMapper(UsuarioRepository usuarioRepository) { this.usuarioRepository = usuarioRepository; }
    public ProveedorResponseDTO toResponse(Proveedor proveedor) {
        var p = proveedor.getPersona();
        return new ProveedorResponseDTO(p.getIdPersona(), p.getNombre(), p.getApellido(), p.getNumDoc(),
                proveedor.getCorreo(), proveedor.getDireccion(), usuarioRepository.existsByPersonaIdPersona(p.getIdPersona()));
    }
}
