package com.examen.ms_hotel;

import jakarta.validation.constraints.NotBlank;

public record HotelRequest(
        @NotBlank(message = "Ingrese el código del hotel")
        String codigo_hotel,

        @NotBlank(message = "Ingrese la descripción")
        String descripcion,

        @NotBlank(message = "Ingrese el código de ciudad")
        String cod_ciudad
) {}