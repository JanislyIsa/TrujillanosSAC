package com.example.TrujillanosSAC.service.impl;

import com.example.TrujillanosSAC.model.EstadoComprobanteVenta;
import com.example.TrujillanosSAC.repository.EstadoComprobanteVentaRepository;
import com.example.TrujillanosSAC.service.service.EstadoComprobanteVentaService;
import org.springframework.stereotype.Service;

@Service("ventasEstadoComprobanteVentaService")
public class EstadoComprobanteVentaServiceImpl extends CatalogoServiceImpl<EstadoComprobanteVenta> implements EstadoComprobanteVentaService {

    public EstadoComprobanteVentaServiceImpl(EstadoComprobanteVentaRepository repository) {
        super(repository, "Estados de comprobante");
    }
}
