package com.examen.ms_prestamos.Prestamo;

import com.examen.ms_prestamos.Detalle_Prestamo.Detalle_PrestamoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PrestamoMapper {

    private final Detalle_PrestamoMapper detalleMapper;

    public Prestamo toEntity(PrestamoRequest request) {
        return Prestamo.builder()
                .fechaPrestamo(request.fechaPrestamo())
                .fechaVencimiento(request.fechaVencimiento())
                .estado(request.estado())
                .build();
    }

    public PrestamoResponse toResponse(Prestamo prestamo) {
        return new PrestamoResponse(
                prestamo.getIdPrestamo(),
                prestamo.getFechaPrestamo(),
                prestamo.getFechaVencimiento(),
                prestamo.getFechaDevolucion(),
                prestamo.getEstado(),
                prestamo.getDetalles()
                        .stream()
                        .map(detalleMapper::toResponse)
                        .collect(Collectors.toList())
        );
    }
}