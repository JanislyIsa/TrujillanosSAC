package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.ProductoMasVendidoDTO;
import com.example.TrujillanosSAC.dto.VentaPorCategoriaDTO;

import java.time.LocalDateTime;
import java.util.List;

/** Reportes agregados de ventas. Solo cuentan los pedidos ya pagados (ver EstadoPedidoCodigo.vendidos()). */
public interface ReporteVentasService {

    List<VentaPorCategoriaDTO> ventasPorCategoria(LocalDateTime desde, LocalDateTime hasta);

    /** @param top cuántos productos devolver como máximo (los de más unidades vendidas primero). */
    List<ProductoMasVendidoDTO> productosMasVendidos(LocalDateTime desde, LocalDateTime hasta, int top);
}
