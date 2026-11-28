package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.ComprobantePagoDTO;
import com.example.TrujillanosSAC.security.ActorVenta;

/** Datos del ticket (comprobante de pago) de un pedido pagado. */
public interface ComprobantePagoService {

    /** Para el endpoint: el cliente solo ve sus pedidos; el empleado, cualquiera. */
    ComprobantePagoDTO obtener(Long pedidoId, ActorVenta actor);

    /** Uso interno (correo del comprobante): sin control de acceso, quien llama ya lo validó. */
    ComprobantePagoDTO armar(Long pedidoId);
}
