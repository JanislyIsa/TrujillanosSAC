package com.example.TrujillanosSAC.repository;

import com.example.TrujillanosSAC.model.EstadoCotizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

@org.springframework.stereotype.Repository("comprasEstadoCotizacionRepository")
public interface EstadoCotizacionRepository extends JpaRepository<EstadoCotizacion, Long> {
    Optional<EstadoCotizacion> findByNombreIgnoreCase(String nombre);
}
