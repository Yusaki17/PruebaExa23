package com.examen.ms_habitacion;

import lombok.Builder;

@Builder
public record HabitacionResponse(
        String codigo_habitacion,
        String codigo_hotel,
        String codigo_categoria,
        String nro_habitacion,
        Integer capacidad_maxima
) {}
