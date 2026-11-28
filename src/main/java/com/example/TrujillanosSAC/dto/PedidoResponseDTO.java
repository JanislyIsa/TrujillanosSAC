package com.example.TrujillanosSAC.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponseDTO(
        Long idPedido,
        LocalDateTime fechaRegistro,
        Long clienteId,
        CatalogoResponseDTO estado,
        BigDecimal total,
        List<DetallePedidoResponseDTO> detalles
) {
}
