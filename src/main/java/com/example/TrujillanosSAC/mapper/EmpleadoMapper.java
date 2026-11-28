package com.example.TrujillanosSAC.mapper;

import com.example.TrujillanosSAC.dto.EmpleadoResponseDTO;
import com.example.TrujillanosSAC.model.Empleado;
import com.example.TrujillanosSAC.repository.UsuarioRepository;
import org.springframework.stereotype.Component;

@Component
public class EmpleadoMapper {
    private final UsuarioRepository usuarioRepository;
    public EmpleadoMapper(UsuarioRepository usuarioRepository) { this.usuarioRepository = usuarioRepository; }
    public EmpleadoResponseDTO toResponse(Empleado empleado) {
        var p = empleado.getPersona();
        return new EmpleadoResponseDTO(p.getIdPersona(), p.getNombre(), p.getApellido(), p.getNumDoc(),
                empleado.getSalario(), empleado.getFechaContratacion(), empleado.getCargo().getIdCargo(),
                empleado.getCargo().getNombre(), usuarioRepository.existsByPersonaIdPersona(p.getIdPersona()));
    }
}
