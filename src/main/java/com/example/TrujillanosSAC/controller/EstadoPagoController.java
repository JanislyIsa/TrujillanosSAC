package com.example.TrujillanosSAC.controller;

import com.example.TrujillanosSAC.model.EstadoPago;
import com.example.TrujillanosSAC.service.service.EstadoPagoService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("ventasEstadoPagoController")
@RequestMapping("/api/v1/ventas/estados-pago")
public class EstadoPagoController extends CatalogoController<EstadoPago> {

    public EstadoPagoController(EstadoPagoService service) {
        super(service);
    }
}
