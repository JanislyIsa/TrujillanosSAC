package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.model.TipoItem;
import com.example.TrujillanosSAC.model.TipoMovimiento;
import com.example.TrujillanosSAC.dto.MovimientoRequest;
import com.example.TrujillanosSAC.dto.ComprobanteResponse;
import com.example.TrujillanosSAC.dto.MovimientoResponse;
import java.time.LocalDate;
import java.util.List;

public interface MovimientoInventarioService {
    ComprobanteResponse registrar(MovimientoRequest request, String responsable);
    ComprobanteResponse comprobante(Long id);
    List<MovimientoResponse> listar(TipoItem tipo, Long idItem, TipoMovimiento movimiento,
            LocalDate desde, LocalDate hasta, Long almacen);
}
