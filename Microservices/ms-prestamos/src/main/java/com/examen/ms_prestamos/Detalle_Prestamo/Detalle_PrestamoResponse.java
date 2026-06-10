package com.examen.ms_prestamos.Detalle_Prestamo;

public record Detalle_PrestamoResponse(
        Long idDetalle,
        Long idPrestamo,
        Long idLibro,
        Integer cantidad
) {
}

