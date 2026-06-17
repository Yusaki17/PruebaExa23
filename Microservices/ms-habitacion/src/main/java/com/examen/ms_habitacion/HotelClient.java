package com.examen.ms_habitacion;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-hotel")  // ✅ Sin url=
public interface HotelClient {

    @GetMapping("/api/v1/hoteles/{codigoHotel}")
    Object getHotelById(@PathVariable("codigoHotel") String codigoHotel);
}
