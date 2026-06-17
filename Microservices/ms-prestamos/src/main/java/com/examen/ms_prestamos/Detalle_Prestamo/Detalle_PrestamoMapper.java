package com.examen.ms_prestamos.Detalle_Prestamo;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class Detalle_PrestamoMapper {

    @Transactional
    public Detalle_PrestamoResponse toResponse(Detalle_Prestamo detalle) {
        return new Detalle_PrestamoResponse(
                detalle.getIdDetalle(),
                detalle.getPrestamo().getIdPrestamo(),
                detalle.getIdLibro(),
                detalle.getCantidad()
        );
    }
}