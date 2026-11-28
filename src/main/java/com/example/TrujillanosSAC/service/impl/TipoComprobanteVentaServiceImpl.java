package com.example.TrujillanosSAC.service.impl;

import com.example.TrujillanosSAC.model.TipoComprobanteVenta;
import com.example.TrujillanosSAC.repository.TipoComprobanteVentaRepository;
import com.example.TrujillanosSAC.service.service.TipoComprobanteVentaService;
import org.springframework.stereotype.Service;

@Service("ventasTipoComprobanteVentaService")
public class TipoComprobanteVentaServiceImpl extends CatalogoServiceImpl<TipoComprobanteVenta> implements TipoComprobanteVentaService {

    public TipoComprobanteVentaServiceImpl(TipoComprobanteVentaRepository repository) {
        super(repository, "Tipos de comprobante");
    }
}
