package com.example.TrujillanosSAC.dto;

import java.math.BigDecimal;

public record DetallePedidoResponseDTO(
        Long idDetalle,
        Long productoId,
        String nombreProducto,
        String presentacion,
        Integer cantidad,
        BigDecimal precioUnitario,
        BigDecimal subtotal
) {
}
