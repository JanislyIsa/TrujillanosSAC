package com.example.TrujillanosSAC.repository;

import com.example.TrujillanosSAC.model.DetalleOrdenCompra;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

@org.springframework.stereotype.Repository("comprasDetalleOrdenCompraRepository")
public interface DetalleOrdenCompraRepository extends JpaRepository<DetalleOrdenCompra, Long> {
    List<DetalleOrdenCompra> findByOrdenCompraIdOrdenCompra(Long ordenCompraId);
}
