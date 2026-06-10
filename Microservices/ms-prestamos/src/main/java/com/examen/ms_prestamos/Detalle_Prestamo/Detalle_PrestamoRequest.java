package com.examen.ms_prestamos.Detalle_Prestamo;

public record Detalle_PrestamoRequest(
        Long idLibro,
        Integer cantidad
) {
}