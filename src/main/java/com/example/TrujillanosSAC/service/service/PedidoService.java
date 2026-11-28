package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.security.ActorVenta;
import com.example.TrujillanosSAC.dto.PedidoRequestDTO;
import com.example.TrujillanosSAC.dto.PedidoResponseDTO;
import com.example.TrujillanosSAC.enums.EstadoPedidoCodigo;

import java.time.LocalDateTime;
import java.util.List;

public interface PedidoService {
    PedidoResponseDTO crear (PedidoRequestDTO request, ActorVenta actor);
    List<PedidoResponseDTO> listar (ActorVenta actor);
    PedidoResponseDTO obtener (Long id, ActorVenta actor);
    /**
     * Búsqueda con filtros opcionales y ordenamiento. Un cliente solo busca entre sus pedidos
     * (se ignora el clienteId que envíe); un empleado puede filtrar por cualquier cliente.
     */
    List<PedidoResponseDTO> buscar (
            Long clienteId,
            EstadoPedidoCodigo estado,
            LocalDateTime desde,
            LocalDateTime hasta,
            String ordenarPor,
            String direccion,
            ActorVenta actor);
    PedidoResponseDTO cancelar (
            Long id,
            ActorVenta actor);
    PedidoResponseDTO cambiarEstado (
            Long id,
            EstadoPedidoCodigo destino);
    /** Cancela los pedidos que siguen pendientes de pago desde antes de {@code limite}. Devuelve cuántos. */
    int cancelarVencidos(LocalDateTime limite);
}
