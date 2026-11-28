package com.example.TrujillanosSAC.enums;

public enum EstadoComprobanteCodigo implements CodigoCatalogo {
    EMITIDO("Emitido");

    private final String nombre;

    EstadoComprobanteCodigo(String nombre) { this.nombre = nombre; }

    @Override public String nombre() { return nombre; }
}
