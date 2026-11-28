package com.example.TrujillanosSAC.controller;

import com.example.TrujillanosSAC.model.MetodoPagoVenta;
import com.example.TrujillanosSAC.service.service.MetodoPagoService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("ventasMetodoPagoController")
@RequestMapping("/api/v1/ventas/metodos-pago")
public class MetodoPagoController extends CatalogoController<MetodoPagoVenta> {

    public MetodoPagoController(MetodoPagoService service) {
        super(service);
    }
}
