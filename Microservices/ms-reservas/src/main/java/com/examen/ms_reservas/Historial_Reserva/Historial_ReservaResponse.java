package com.examen.ms_reservas.Historial_Reserva;

import java.time.LocalDate;

public record Historial_ReservaResponse(
        Long idHistorial,
        Long idReserva,
        String estadoAnterior,
        String estadoNuevo,
        LocalDate fechaCambio,
        String observacion
) {
}