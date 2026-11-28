package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.PersonaRequestDTO;
import com.example.TrujillanosSAC.dto.PersonaResponseDTO;
import com.example.TrujillanosSAC.service.generic.CrudService;
import java.util.Optional;

public interface PersonaService extends CrudService<PersonaRequestDTO, PersonaResponseDTO, Long> {
    Optional<PersonaResponseDTO> buscarPorNumeroDocumento(String numeroDocumento);
}
