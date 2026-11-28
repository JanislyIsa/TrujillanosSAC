package com.example.TrujillanosSAC.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SolicitudAutomaticaRequest(
        @NotNull @Positive Long idProveedor
) {
}
