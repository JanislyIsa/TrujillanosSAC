package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.ResultadoCobro;
import com.example.TrujillanosSAC.dto.SolicitudCobro;

/**
 * Cobro con tarjeta o Yape. La implementación es {@link CulqiPasarela}.
 */
public interface PasarelaPago {
    ResultadoCobro cobrar(SolicitudCobro solicitud);
}
