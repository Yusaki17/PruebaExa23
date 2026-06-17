package com.examen.ms_hotel;

import org.springframework.stereotype.Service;

@Service
public class HotelMapper {

    public Hotel toHotel(HotelRequest request) {
        return Hotel.builder()
                .codigo_hotel(request.codigo_hotel())
                .descripcion(request.descripcion())
                .cod_ciudad(request.cod_ciudad())
                .build();
    }

    public HotelResponse toHotelResponse(Hotel hotel) {
        return HotelResponse.builder()
                .codigo_hotel(hotel.getCodigo_hotel())
                .descripcion(hotel.getDescripcion())
                .cod_ciudad(hotel.getCod_ciudad())
                .build();
    }
}