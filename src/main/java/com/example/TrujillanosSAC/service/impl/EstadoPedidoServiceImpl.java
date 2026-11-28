package com.example.TrujillanosSAC.service.impl;

import com.example.TrujillanosSAC.model.EstadoPedido;
import com.example.TrujillanosSAC.repository.EstadoPedidoRepository;
import com.example.TrujillanosSAC.service.service.EstadoPedidoService;
import org.springframework.stereotype.Service;

@Service("ventasEstadoPedidoService")
public class EstadoPedidoServiceImpl extends CatalogoServiceImpl<EstadoPedido> implements EstadoPedidoService {

    public EstadoPedidoServiceImpl(EstadoPedidoRepository repository) {
        super(repository, "Estados de pedido");
    }
}
