package com.example.TrujillanosSAC.mapper;

import com.example.TrujillanosSAC.dto.PagoCompraResponseDTO;
import com.example.TrujillanosSAC.model.PagoCompra;
import org.springframework.stereotype.Component;

@Component
public class PagoCompraMapper {
    public PagoCompraResponseDTO toResponse(PagoCompra pago) {
        return new PagoCompraResponseDTO(
                pago.getIdPago(), pago.getMonto(), pago.getFechaPago(),
                pago.getComprobanteCompra().getIdComprobante(), pago.getMetodoPago().getIdMetodo(),
                pago.getMetodoPago().getNombre());
    }
}
