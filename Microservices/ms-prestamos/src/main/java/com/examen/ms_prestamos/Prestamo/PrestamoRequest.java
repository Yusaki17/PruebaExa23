package com.examen.ms_prestamos.Prestamo;

import com.examen.ms_prestamos.Detalle_Prestamo.Detalle_PrestamoRequest;

import java.time.LocalDate;
import java.util.List;

public record PrestamoRequest(
        LocalDate fechaPrestamo,
        LocalDate fechaVencimiento,
        String estado,
        List<Detalle_PrestamoRequest> detalles
) {
}