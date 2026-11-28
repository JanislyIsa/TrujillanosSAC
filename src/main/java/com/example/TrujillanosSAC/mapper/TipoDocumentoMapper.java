package com.example.TrujillanosSAC.mapper;

import com.example.TrujillanosSAC.dto.TipoDocumentoResponseDTO;
import com.example.TrujillanosSAC.model.TipoDocumento;
import org.springframework.stereotype.Component;

@Component
public class TipoDocumentoMapper {
    public TipoDocumentoResponseDTO toResponse(TipoDocumento tipo) {
        return new TipoDocumentoResponseDTO(tipo.getIdDocumento(), tipo.getNombre(), tipo.getAbreviatura(), tipo.getLongitud());
    }
}
