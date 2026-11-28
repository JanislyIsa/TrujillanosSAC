package com.example.TrujillanosSAC.dto;

import com.example.TrujillanosSAC.enums.TipoComprobanteCodigo;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ComprobanteVentaRequestDTO(
        @NotNull
        @Positive
        Long pedidoId,
        @NotNull
        TipoComprobanteCodigo tipo) {
}
