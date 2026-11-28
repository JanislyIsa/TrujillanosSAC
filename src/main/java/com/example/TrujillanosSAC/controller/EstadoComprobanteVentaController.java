package com.example.TrujillanosSAC.controller;

import com.example.TrujillanosSAC.model.EstadoComprobanteVenta;
import com.example.TrujillanosSAC.service.service.EstadoComprobanteVentaService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("ventasEstadoComprobanteVentaController")
@RequestMapping("/api/v1/ventas/estados-comprobante")
public class EstadoComprobanteVentaController extends CatalogoController<EstadoComprobanteVenta> {

    public EstadoComprobanteVentaController(EstadoComprobanteVentaService service) {
        super(service);
    }
}
