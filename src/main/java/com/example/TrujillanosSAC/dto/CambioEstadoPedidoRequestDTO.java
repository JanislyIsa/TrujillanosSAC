package com.example.TrujillanosSAC.dto;

import com.example.TrujillanosSAC.enums.EstadoPedidoCodigo;
import jakarta.validation.constraints.NotNull;

public record CambioEstadoPedidoRequestDTO(
        @NotNull
        EstadoPedidoCodigo estado
) {
}
