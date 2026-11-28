package com.example.TrujillanosSAC.dto;

public record ComprobanteResponse(
        MovimientoResponse movimiento,
        String responsable,
        String motivo
) {
}
