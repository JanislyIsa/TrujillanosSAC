package com.example.TrujillanosSAC.service.impl;

import com.example.TrujillanosSAC.service.service.FacturacionElectronica;

import com.example.TrujillanosSAC.model.ComprobanteVenta;
import com.example.TrujillanosSAC.enums.EstadoSunat;
import org.springframework.stereotype.Component;

/** Implementación mientras no exista integración con SUNAT: el comprobante queda como NO_ENVIADO. */
@Component
public class SinFacturacionElectronica implements FacturacionElectronica {

    @Override
    public EstadoSunat enviar(ComprobanteVenta comprobante) {
        return EstadoSunat.NO_ENVIADO;
    }
}
