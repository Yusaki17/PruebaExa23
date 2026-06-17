package com.examen.ms_habitacion;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record HabitacionRequest(
        @NotBlank(message = "Ingrese el código de habitación")
        String codigo_habitacion,

        @NotBlank(message = "Ingrese el código del hotel")
        String codigo_hotel,

        @NotBlank(message = "Ingrese el código de categoría")
        String codigo_categoria,

        @NotBlank(message = "Ingrese el número de habitación")
        String nro_habitacion,

        @NotNull(message = "Ingrese la capacidad máxima")
        Integer capacidad_maxima
) {}
