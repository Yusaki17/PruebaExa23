package com.examen.ms_reservas.Reserva;

import com.examen.ms_reservas.Historial_Reserva.Historial_ReservaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ReservaMapper {

    private final Historial_ReservaMapper historialMapper;

    public Reserva toEntity(ReservaRequest request) {
        return Reserva.builder()
                .idLibro(request.idLibro())
                .fechaReserva(request.fechaReserva())
                .fechaExpiracion(request.fechaExpiracion())
                .estado(request.estado())
                .build();
    }

    public ReservaResponse toResponse(Reserva reserva) {
        return new ReservaResponse(
                reserva.getIdReserva(),
                reserva.getIdLibro(),
                reserva.getFechaReserva(),
                reserva.getFechaExpiracion(),
                reserva.getEstado(),
                reserva.getHistorial()
                        .stream()
                        .map(historialMapper::toResponse)
                        .collect(Collectors.toList())
        );
    }
}