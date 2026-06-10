package com.examen.ms_prestamos.Devolucion;

import java.time.LocalDate;

public record DevolucionResponse(
        Long idDevolucion,
        Long idPrestamo,
        LocalDate fechaDevolucion,
        String observacion,
        String estado
) {
}