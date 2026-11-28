package com.example.TrujillanosSAC.repository;

import com.example.TrujillanosSAC.model.EstadoComprobanteCompra;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

@org.springframework.stereotype.Repository("comprasEstadoComprobanteCompraRepository")
public interface EstadoComprobanteCompraRepository extends JpaRepository<EstadoComprobanteCompra, Long> {
    Optional<EstadoComprobanteCompra> findByNombreIgnoreCase(String nombre);
}
