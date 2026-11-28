package com.example.TrujillanosSAC.repository;

import com.example.TrujillanosSAC.model.DetalleCotizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

@org.springframework.stereotype.Repository("comprasDetalleCotizacionRepository")
public interface DetalleCotizacionRepository extends JpaRepository<DetalleCotizacion, Long> {
    List<DetalleCotizacion> findByCotizacionIdCotizacion(Long cotizacionId);
}
