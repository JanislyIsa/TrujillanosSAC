package com.example.TrujillanosSAC.repository;

import com.example.TrujillanosSAC.model.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    @Query("""
            select m
            from Movimiento m
            left join fetch m.almacen
            order by m.idMovimiento desc
            """)
    List<Movimiento> findAllParaInventario();

}
