package com.example.TrujillanosSAC.repository;

import com.example.TrujillanosSAC.model.EstadoPago;
import org.springframework.stereotype.Repository;

@Repository("ventasEstadoPagoRepository")
public interface EstadoPagoRepository extends CatalogoRepository<EstadoPago> {
}
