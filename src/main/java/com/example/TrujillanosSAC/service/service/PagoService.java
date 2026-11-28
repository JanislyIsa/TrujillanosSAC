package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.security.ActorVenta;
import com.example.TrujillanosSAC.dto.PagoCulqiRequestDTO;
import com.example.TrujillanosSAC.dto.PagoResponseDTO;

import java.util.List;

public interface PagoService {
    /** Cobra con el token de Culqi Checkout (tarjeta o Yape). */
    PagoResponseDTO pagarConCulqi(PagoCulqiRequestDTO request, ActorVenta actor);
    /** Empleado sin pedidoId: todos los pagos. Cliente: solo los de sus pedidos. */
    List<PagoResponseDTO> listar(Long pedidoId, ActorVenta actor);
}
