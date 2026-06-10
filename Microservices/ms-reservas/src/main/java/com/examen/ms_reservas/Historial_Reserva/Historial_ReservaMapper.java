package com.examen.ms_reservas.Historial_Reserva;

import org.springframework.stereotype.Component;

@Component
public class Historial_ReservaMapper {

    public Historial_ReservaResponse toResponse(Historial_Reserva historial) {
        return new Historial_ReservaResponse(
                historial.getIdHistorial(),
                historial.getReserva().getIdReserva(),
                historial.getEstadoAnterior(),
                historial.getEstadoNuevo(),
                historial.getFechaCambio(),
                historial.getObservacion()
        );
    }
}