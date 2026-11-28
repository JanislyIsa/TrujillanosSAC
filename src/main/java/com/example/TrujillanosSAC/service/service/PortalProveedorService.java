package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.CotizacionProveedorRequestDTO;
import com.example.TrujillanosSAC.dto.CotizacionResponseDTO;
import com.example.TrujillanosSAC.dto.OrdenProveedorResponseDTO;
import com.example.TrujillanosSAC.dto.SolicitudProveedorResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface PortalProveedorService {
    Long proveedorId(String username);
    CotizacionResponseDTO enviarCotizacion(CotizacionProveedorRequestDTO request, String username);
    Page<SolicitudProveedorResponseDTO> solicitudes(String username, String buscar, Pageable pageable);
    SolicitudProveedorResponseDTO solicitud(Long id, String username);
    List<OrdenProveedorResponseDTO> ordenes(List<Long> cotizacionIds, String username);
}
