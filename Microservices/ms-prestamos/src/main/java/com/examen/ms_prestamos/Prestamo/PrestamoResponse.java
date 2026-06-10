package com.examen.ms_prestamos.Prestamo;

import com.examen.ms_prestamos.Detalle_Prestamo.Detalle_PrestamoResponse;

import java.time.LocalDate;
import java.util.List;

public record PrestamoResponse(
        Long idPrestamo,
        LocalDate fechaPrestamo,
        LocalDate fechaVencimiento,
        LocalDate fechaDevolucion,
        String estado,
        List<Detalle_PrestamoResponse> detalles
) {
}
