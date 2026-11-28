package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.CatalogoResponse;

import java.util.List;
import java.util.Map;

public interface MaestrosInventarioService {
    Map<String, List<CatalogoResponse>> catalogos();
}
