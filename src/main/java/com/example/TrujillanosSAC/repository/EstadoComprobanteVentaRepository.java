package com.example.TrujillanosSAC.repository;

import com.example.TrujillanosSAC.model.EstadoComprobanteVenta;
import org.springframework.stereotype.Repository;

@Repository("ventasEstadoComprobanteVentaRepository")
public interface EstadoComprobanteVentaRepository extends CatalogoRepository<EstadoComprobanteVenta> {
}
