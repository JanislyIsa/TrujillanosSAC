package com.example.TrujillanosSAC.service.impl;

import com.example.TrujillanosSAC.model.MetodoPagoVenta;
import com.example.TrujillanosSAC.repository.MetodoPagoVentaRepository;
import com.example.TrujillanosSAC.service.service.MetodoPagoService;
import org.springframework.stereotype.Service;

@Service("ventasMetodoPagoService")
public class MetodoPagoServiceImpl extends CatalogoServiceImpl<MetodoPagoVenta> implements MetodoPagoService {

    public MetodoPagoServiceImpl(MetodoPagoVentaRepository repository) {
        super(repository, "Métodos de pago");
    }
}
