package com.example.TrujillanosSAC.service.service;
import com.example.TrujillanosSAC.dto.SolicitudRequest;
import com.example.TrujillanosSAC.dto.FaltanteResponse;
import com.example.TrujillanosSAC.dto.SolicitudResponse;
import java.util.List;

public interface SolicitudInventarioService {
    List<FaltanteResponse> faltantes();
    SolicitudResponse crear(SolicitudRequest request, String username);
    SolicitudResponse automatica(Long idProveedor, String username);
    List<SolicitudResponse> listar();
    SolicitudResponse obtener(Long id);
}
