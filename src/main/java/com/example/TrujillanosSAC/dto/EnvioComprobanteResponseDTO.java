package com.example.TrujillanosSAC.dto;

/** Respuesta del reenvío del comprobante: el mensaje para mostrar y a qué correo se envió. */
public record EnvioComprobanteResponseDTO(String mensaje, String destinatario) {
}
