package com.example.TrujillanosSAC.security;

import java.text.Normalizer;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Módulos del panel a los que entra un empleado según su cargo (tabla CARGOS).
 * El cargo es distinto del rol: el rol (ADMIN, EMPLEADO, CLIENTE, PROVEEDOR) lo maneja {@link PermisosPorRol}.
 * Estos datos solo informan al frontend qué módulos mostrar; quien decide el acceso es el backend.
 */
public final class AccesoPorCargo {

    public enum Modulo { INVENTARIO, COMPRAS, VENTAS }

    private static final Map<String, Set<Modulo>> MODULOS = Map.of(
            "ADMIN", EnumSet.allOf(Modulo.class),
            "ADMINISTRADOR", EnumSet.allOf(Modulo.class),
            "JEFE_COMPRAS", EnumSet.of(Modulo.COMPRAS),
            "JEFE_DE_COMPRAS", EnumSet.of(Modulo.COMPRAS),
            "JEFE_VENTAS", EnumSet.of(Modulo.VENTAS),
            "JEFE_DE_VENTAS", EnumSet.of(Modulo.VENTAS),
            "ALMACENERO", EnumSet.of(Modulo.INVENTARIO));

    private AccesoPorCargo() {
    }

    /** true si el cargo (por ejemplo "Jefe de Compras") puede entrar al módulo. */
    public static boolean puedeAcceder(String cargo, Modulo modulo) {
        if (cargo == null || cargo.isBlank()) {
            return false;
        }
        return MODULOS.getOrDefault(normalizar(cargo), Set.of()).contains(modulo);
    }

    /** "Jefe de Compras" -> "JEFE_DE_COMPRAS" (sin tildes, mayúsculas y con guion bajo). */
    private static String normalizar(String valor) {
        String sinTildes = Normalizer.normalize(valor, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return sinTildes.trim().toUpperCase(Locale.ROOT).replace(' ', '_');
    }
}
