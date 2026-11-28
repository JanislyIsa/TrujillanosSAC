package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.CotizacionRequestDTO;
import com.example.TrujillanosSAC.dto.CotizacionResponseDTO;
import com.example.TrujillanosSAC.dto.CotizacionesResumenResponseDTO;
import com.example.TrujillanosSAC.service.generic.CrudService;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

public interface CotizacionService extends CrudService<CotizacionRequestDTO, CotizacionResponseDTO, Long> {
    List<CotizacionResponseDTO> listarPorSolicitud(Long solicitudId);
    List<CotizacionResponseDTO> listarPorProveedor(Long proveedorId);
    Page<CotizacionResponseDTO> listarPagina(String buscar, Pageable pageable);
    Page<CotizacionResponseDTO> listarPaginaPorProveedor(Long proveedorId, String buscar, Pageable pageable);
    long contarPendientes();
    CotizacionesResumenResponseDTO resumen();
    CotizacionesResumenResponseDTO resumenPorProveedor(Long proveedorId);
    CotizacionResponseDTO aceptar(Long id);
    CotizacionResponseDTO rechazar(Long id);
}
