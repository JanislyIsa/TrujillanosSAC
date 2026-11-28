package com.example.TrujillanosSAC.mapper;

import com.example.TrujillanosSAC.dto.RolResponseDTO;
import com.example.TrujillanosSAC.model.Rol;
import org.springframework.stereotype.Component;

@Component
public class RolMapper {
    public RolResponseDTO toResponse(Rol rol) { return new RolResponseDTO(rol.getIdRol(), rol.getNombre()); }
}
