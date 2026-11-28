package com.example.TrujillanosSAC.exception;

import com.example.TrujillanosSAC.controller.CatalogoController;
import com.example.TrujillanosSAC.controller.ComprobantePagoController;
import com.example.TrujillanosSAC.controller.ComprobanteVentaController;
import com.example.TrujillanosSAC.controller.EstadoComprobanteVentaController;
import com.example.TrujillanosSAC.controller.EstadoPagoController;
import com.example.TrujillanosSAC.controller.EstadoPedidoController;
import com.example.TrujillanosSAC.controller.MetodoPagoController;
import com.example.TrujillanosSAC.controller.PagoController;
import com.example.TrujillanosSAC.controller.PedidoController;
import com.example.TrujillanosSAC.controller.ProductoVentaController;
import com.example.TrujillanosSAC.controller.ReporteVentasController;
import com.example.TrujillanosSAC.controller.TipoComprobanteVentaController;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.PessimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;

/**
 * Errores propios de ventas que el GlobalExceptionHandler no cubre. Los demás
 * (no encontrado, regla de negocio, validación) siguen saliendo por el handler global.
 */
@RestControllerAdvice(assignableTypes = {CatalogoController.class, ComprobantePagoController.class, ComprobanteVentaController.class, EstadoComprobanteVentaController.class, EstadoPagoController.class, EstadoPedidoController.class, MetodoPagoController.class, PagoController.class, PedidoController.class, ProductoVentaController.class, ReporteVentasController.class, TipoComprobanteVentaController.class})
@Order(Ordered.HIGHEST_PRECEDENCE)
public class VentasExceptionHandler {

    /** Lo lanza inventario al registrar el movimiento de stock (por ejemplo, stock insuficiente). */
    @ExceptionHandler(InventarioException.class)
    public ResponseEntity<ErrorResponseDTO> inventario(InventarioException ex, HttpServletRequest request) {
        return respuesta(ex.getEstado(), ex.getMessage(), request);
    }

    /** Por ejemplo, borrar un método de pago que ya tiene pagos registrados. */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponseDTO> integridad(DataIntegrityViolationException ex, HttpServletRequest request) {
        return respuesta(HttpStatus.CONFLICT, "El registro está en uso o ya existe", request);
    }

    @ExceptionHandler(PessimisticLockingFailureException.class)
    public ResponseEntity<ErrorResponseDTO> bloqueo(PessimisticLockingFailureException ex, HttpServletRequest request) {
        return respuesta(HttpStatus.CONFLICT, "Otro usuario está modificando el mismo pedido; intente nuevamente", request);
    }

    /** Parámetros de la URL inválidos, por ejemplo /pedidos/-1. */
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ErrorResponseDTO> parametros(HandlerMethodValidationException ex, HttpServletRequest request) {
        return respuesta(HttpStatus.BAD_REQUEST, "Parámetros inválidos", request);
    }

    /**
     * Un parámetro que no se puede convertir: fecha que no es ISO (desde=01-09-2026)
     * o un estado que no existe (estado=ANULADA). Responde 400 con el formato de error del proyecto.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponseDTO> tipoParametro(MethodArgumentTypeMismatchException ex, HttpServletRequest request) {
        return respuesta(HttpStatus.BAD_REQUEST, "El parámetro '" + ex.getName() + "' tiene un formato inválido: "
                + ex.getValue(), request);
    }

    private static ResponseEntity<ErrorResponseDTO> respuesta(HttpStatus status, String mensaje, HttpServletRequest request) {
        return ResponseEntity.status(status).body(new ErrorResponseDTO(LocalDateTime.now(), status.value(),
                status.getReasonPhrase(), mensaje, request.getRequestURI(), null));
    }
}
