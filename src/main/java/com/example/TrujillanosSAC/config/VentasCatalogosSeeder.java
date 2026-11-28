package com.example.TrujillanosSAC.config;

import com.example.TrujillanosSAC.model.Catalogo;
import com.example.TrujillanosSAC.repository.CatalogoRepository;
import com.example.TrujillanosSAC.enums.CodigoCatalogo;
import com.example.TrujillanosSAC.enums.EstadoComprobanteCodigo;
import com.example.TrujillanosSAC.model.EstadoComprobanteVenta;
import com.example.TrujillanosSAC.repository.EstadoComprobanteVentaRepository;
import com.example.TrujillanosSAC.model.EstadoPago;
import com.example.TrujillanosSAC.enums.EstadoPagoCodigo;
import com.example.TrujillanosSAC.repository.EstadoPagoRepository;
import com.example.TrujillanosSAC.model.EstadoPedido;
import com.example.TrujillanosSAC.enums.EstadoPedidoCodigo;
import com.example.TrujillanosSAC.repository.EstadoPedidoRepository;
import com.example.TrujillanosSAC.enums.MetodoPagoCodigo;
import com.example.TrujillanosSAC.model.MetodoPagoVenta;
import com.example.TrujillanosSAC.repository.MetodoPagoVentaRepository;
import com.example.TrujillanosSAC.enums.TipoComprobanteCodigo;
import com.example.TrujillanosSAC.model.TipoComprobanteVenta;
import com.example.TrujillanosSAC.repository.TipoComprobanteVentaRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Supplier;

/**
 * Registra los códigos que el programa necesita (si faltan) al arrancar con app.seed.habilitado=true.
 * Reemplaza al antiguo EstadoPedidoSeeder. En Oracle lo mismo lo hace el script de catálogos de ventas.
 */
@Configuration
@ConditionalOnProperty(name = "app.seed.habilitado", havingValue = "true", matchIfMissing = true)
public class VentasCatalogosSeeder {

    @Bean
    CommandLineRunner crearCatalogosVentas(EstadoPedidoRepository estadosPedido,
                                           EstadoPagoRepository estadosPago,
                                           MetodoPagoVentaRepository metodosPago,
                                           TipoComprobanteVentaRepository tiposComprobante,
                                           EstadoComprobanteVentaRepository estadosComprobante) {
        return args -> {
            registrar(estadosPedido, EstadoPedido::new, EstadoPedidoCodigo.values());
            registrar(estadosPago, EstadoPago::new, EstadoPagoCodigo.values());
            registrar(metodosPago, MetodoPagoVenta::new, MetodoPagoCodigo.values());
            registrar(tiposComprobante, TipoComprobanteVenta::new, TipoComprobanteCodigo.values());
            registrar(estadosComprobante, EstadoComprobanteVenta::new, EstadoComprobanteCodigo.values());
        };
    }

    static <E extends Catalogo> void registrar(CatalogoRepository<E> repository, Supplier<E> fabrica,
                                               CodigoCatalogo[] codigos) {
        for (CodigoCatalogo codigo : codigos) {
            if (repository.findByCodigo(codigo.name()).isPresent()) {
                continue;
            }
            // METODO_PAGO lo comparte compras: si ya existe un registro con ese nombre y sin código, se reutiliza.
            E entidad = repository.findFirstByNombreIgnoreCase(codigo.nombre())
                    .filter(existente -> existente.getCodigo() == null)
                    .orElseGet(fabrica);
            entidad.setCodigo(codigo.name());
            if (entidad.getNombre() == null) {
                entidad.setNombre(codigo.nombre());
            }
            repository.save(entidad);
        }
    }
}
