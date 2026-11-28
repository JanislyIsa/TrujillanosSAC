package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.OrdenCompraRequestDTO;
import com.example.TrujillanosSAC.dto.OrdenCompraResponseDTO;
import com.example.TrujillanosSAC.dto.OrdenCompraListadoResponseDTO;
import com.example.TrujillanosSAC.dto.OrdenesResumenResponseDTO;
import com.example.TrujillanosSAC.service.generic.CrudService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrdenCompraService extends CrudService<OrdenCompraRequestDTO, OrdenCompraResponseDTO, Long> {
    OrdenCompraResponseDTO generarDesdeCotizacion(Long cotizacionId, String descripcion);
    Page<OrdenCompraListadoResponseDTO> listarPagina(String buscar, Pageable pageable);
    OrdenesResumenResponseDTO resumen();
}
