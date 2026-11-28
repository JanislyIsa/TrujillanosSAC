package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.AsignarRolesRequestDTO;
import com.example.TrujillanosSAC.dto.UsuarioRequestDTO;
import com.example.TrujillanosSAC.dto.UsuarioResponseDTO;
import com.example.TrujillanosSAC.service.generic.CrudService;

public interface UsuarioService extends CrudService<UsuarioRequestDTO, UsuarioResponseDTO, Long> {
    UsuarioResponseDTO asignarRoles(Long id, AsignarRolesRequestDTO request);
}
