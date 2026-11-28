package com.example.TrujillanosSAC.service.impl;

import com.example.TrujillanosSAC.model.Producto;
import com.example.TrujillanosSAC.exception.InventarioException;
import com.example.TrujillanosSAC.repository.ProductoRepository;
import com.example.TrujillanosSAC.service.service.ProductoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private static final String PRESENTACION_PRINCIPAL_VENTA = "Paquete";

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Producto> listarProductos() {
        return productoRepository.findByPresentacionNombreIgnoreCaseOrderByNombre(PRESENTACION_PRINCIPAL_VENTA)
                .stream().filter(p -> Boolean.TRUE.equals(p.getActivo())).toList();
    }

    @Override
    public Producto obtenerProductoPorId(Long id) {
        return productoRepository.findByIdConPresentacion(id)
                .orElseThrow(() -> InventarioException.noEncontrado("Producto"));
    }

    @Override
    public List<Producto> listarPresentacionesDelProducto(Long id) {
        Producto producto = obtenerProductoPorId(id);
        return productoRepository.findByNombreConPresentacion(producto.getNombre()).stream()
                .filter(p -> Boolean.TRUE.equals(p.getActivo())).toList();
    }
}
