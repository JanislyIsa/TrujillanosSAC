package com.example.TrujillanosSAC.service.impl;

import com.example.TrujillanosSAC.model.EstadoPago;
import com.example.TrujillanosSAC.repository.EstadoPagoRepository;
import com.example.TrujillanosSAC.service.service.EstadoPagoService;
import org.springframework.stereotype.Service;

@Service("ventasEstadoPagoService")
public class EstadoPagoServiceImpl extends CatalogoServiceImpl<EstadoPago> implements EstadoPagoService {

    public EstadoPagoServiceImpl(EstadoPagoRepository repository) {
        super(repository, "Estados de pago");
    }
}
