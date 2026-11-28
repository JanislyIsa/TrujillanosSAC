package com.example.TrujillanosSAC.repository;

import com.example.TrujillanosSAC.model.EstadoPedido;
import org.springframework.stereotype.Repository;

@Repository("ventasEstadoPedidoRepository")
public interface EstadoPedidoRepository extends CatalogoRepository<EstadoPedido> {
}
