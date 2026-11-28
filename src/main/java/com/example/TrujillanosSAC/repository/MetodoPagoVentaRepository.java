package com.example.TrujillanosSAC.repository;

import com.example.TrujillanosSAC.model.MetodoPagoVenta;
import org.springframework.stereotype.Repository;

@Repository("ventasMetodoPagoRepository")
public interface MetodoPagoVentaRepository extends CatalogoRepository<MetodoPagoVenta> {
}
