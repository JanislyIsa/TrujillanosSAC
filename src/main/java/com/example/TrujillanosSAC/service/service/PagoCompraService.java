package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.PagoCompraRequestDTO;
import com.example.TrujillanosSAC.dto.PagoCompraResponseDTO;
import com.example.TrujillanosSAC.service.generic.CrudService;

public interface PagoCompraService extends CrudService<PagoCompraRequestDTO, PagoCompraResponseDTO, Long> {
    PagoCompraResponseDTO create(PagoCompraRequestDTO request, String responsable);
}
