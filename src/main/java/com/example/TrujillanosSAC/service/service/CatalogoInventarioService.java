package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.dto.InsumoRequest;
import com.example.TrujillanosSAC.dto.ProductoRequest;
import com.example.TrujillanosSAC.dto.CatalogoResponse;
import com.example.TrujillanosSAC.dto.ItemResponse;
import com.example.TrujillanosSAC.model.EstadoStock;
import com.example.TrujillanosSAC.model.TipoItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Map;

public interface CatalogoInventarioService {
    List<ItemResponse> listar(TipoItem tipo, String buscar, Long almacen, EstadoStock estado);
    List<ItemResponse> listar(TipoItem tipo, String buscar, Long almacen, Boolean activo, EstadoStock estado);
    Page<ItemResponse> listarPagina(TipoItem tipo, String buscar, Long almacen, Boolean activo,
                                    EstadoStock estado, Pageable pageable);
    List<CatalogoResponse> proveedores();
    Map<String, List<CatalogoResponse>> catalogos();
    ItemResponse obtener(TipoItem tipo, Long id);
    ItemResponse crearProducto(ProductoRequest request, String responsable);
    ItemResponse editarProducto(Long id, ProductoRequest request);
    ItemResponse crearInsumo(InsumoRequest request, String responsable);
    ItemResponse editarInsumo(Long id, InsumoRequest request);
    void eliminar(TipoItem tipo, Long id);
}
