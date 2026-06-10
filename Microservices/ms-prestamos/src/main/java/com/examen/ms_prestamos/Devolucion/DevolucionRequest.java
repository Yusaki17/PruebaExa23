package com.examen.ms_prestamos.Devolucion;

import java.time.LocalDate;

public record DevolucionRequest(
        Long idPrestamo,
        LocalDate fechaDevolucion,
        String observacion,
        String estado
) {
}