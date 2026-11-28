package com.example.TrujillanosSAC.dto;

import java.time.LocalDateTime;

public record NotificacionResponse(
        Long id,
        AlertaResponse alerta,
        LocalDateTime creadaEn,
        LocalDateTime leidaEn
) {
}
