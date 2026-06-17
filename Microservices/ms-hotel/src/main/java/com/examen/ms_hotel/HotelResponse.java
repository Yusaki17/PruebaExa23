package com.examen.ms_hotel;

import lombok.Builder;

@Builder
public record HotelResponse(
        String codigo_hotel,
        String descripcion,
        String cod_ciudad
) {}