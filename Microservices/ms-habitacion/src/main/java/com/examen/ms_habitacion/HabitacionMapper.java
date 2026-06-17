package com.examen.ms_habitacion;

import org.springframework.stereotype.Service;

@Service
public class HabitacionMapper {

    public Habitacion toHabitacion(HabitacionRequest request) {
        return Habitacion.builder()
                .codigo_habitacion(request.codigo_habitacion())
                .codigo_hotel(request.codigo_hotel())
                .codigo_categoria(request.codigo_categoria())
                .nro_habitacion(request.nro_habitacion())
                .capacidad_maxima(request.capacidad_maxima())
                .build();
    }

    public HabitacionResponse toHabitacionResponse(Habitacion habitacion) {
        return HabitacionResponse.builder()
                .codigo_habitacion(habitacion.getCodigo_habitacion())
                .codigo_hotel(habitacion.getCodigo_hotel())
                .codigo_categoria(habitacion.getCodigo_categoria())
                .nro_habitacion(habitacion.getNro_habitacion())
                .capacidad_maxima(habitacion.getCapacidad_maxima())
                .build();
    }
}
