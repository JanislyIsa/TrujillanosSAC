package com.example.TrujillanosSAC.dto;

public record SolicitudDetalleResponse(
        Long idInsumo,
        String nombre,
        Integer cantidad,
        String unidad
) {
}
