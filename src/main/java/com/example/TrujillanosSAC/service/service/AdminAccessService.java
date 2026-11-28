package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.AdminModuleDto;

import java.util.List;

public interface AdminAccessService {
    boolean puedeAbrirPanel(String username);

    String obtenerCargo(String username);

    List<AdminModuleDto> obtenerModulos(String username);

    boolean puedeAccederA(String username, String url);
}
