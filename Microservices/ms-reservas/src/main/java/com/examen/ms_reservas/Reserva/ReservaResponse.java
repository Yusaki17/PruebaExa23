package com.examen.ms_reservas.Reserva;

import com.examen.ms_reservas.Historial_Reserva.Historial_ReservaResponse;

import java.time.LocalDate;
import java.util.List;

public record ReservaResponse(
        Long idReserva,
        Long idLibro,
        LocalDate fechaReserva,
        LocalDate fechaExpiracion,
        String estado,
        List<Historial_ReservaResponse> historial
) {
}