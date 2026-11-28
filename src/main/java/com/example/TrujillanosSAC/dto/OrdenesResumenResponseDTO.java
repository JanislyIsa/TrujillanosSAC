package com.example.TrujillanosSAC.dto;

import java.math.BigDecimal;

public record OrdenesResumenResponseDTO(long total, long pendientes, BigDecimal montoPendiente) {}
