package com.examen.ms_reservas.Reserva;

import java.time.LocalDate;

public record ReservaRequest(
        Long idLibro,
        LocalDate fechaReserva,
        LocalDate fechaExpiracion,
        String estado
) {
}