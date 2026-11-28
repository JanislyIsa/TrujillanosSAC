package com.example.TrujillanosSAC.service.service;

import com.example.TrujillanosSAC.model.Producto;

import java.util.List;

public interface ProductoService {
    List<Producto> listarProductos();

    Producto obtenerProductoPorId(Long id);

    List<Producto> listarPresentacionesDelProducto(Long id);
}
