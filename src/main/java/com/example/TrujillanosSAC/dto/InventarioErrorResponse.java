package com.example.TrujillanosSAC.dto;

import java.time.LocalDateTime;
import java.util.Map;

public record InventarioErrorResponse(
        int estado,
        String mensaje,
        String ruta,
        LocalDateTime fechaHora,
        Map<String, String> errores
) {
}
