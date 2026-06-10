package com.examen.ms_prestamos.Devolucion;

import org.springframework.stereotype.Component;

@Component
public class DevolucionMapper {

    public DevolucionResponse toResponse(Devolucion devolucion) {
        return new DevolucionResponse(
                devolucion.getIdDevolucion(),
                devolucion.getPrestamo().getIdPrestamo(),
                devolucion.getFechaDevolucion(),
                devolucion.getObservacion(),
                devolucion.getEstado()
        );
    }
}
