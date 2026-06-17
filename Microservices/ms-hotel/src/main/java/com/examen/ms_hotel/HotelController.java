package com.examen.ms_hotel;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hoteles")
@RequiredArgsConstructor
@Slf4j
public class HotelController {

    private final HotelService service;

    @PostMapping
    public ResponseEntity<String> createHotel(@Valid @RequestBody HotelRequest request) {
        return ResponseEntity.ok(service.createHotel(request));
    }

    @GetMapping("/{codigoHotel}")
    public ResponseEntity<HotelResponse> getHotelById(@PathVariable("codigoHotel") String codigoHotel) {
        return ResponseEntity.ok(service.getHotelById(codigoHotel));
    }

    @GetMapping
    public ResponseEntity<List<HotelResponse>> getHoteles() {
        return ResponseEntity.ok(service.getHoteles());
    }

    @PutMapping
    public ResponseEntity<Void> updateHotel(@Valid @RequestBody HotelRequest request) {
        service.updateHotel(request);
        return ResponseEntity.accepted().build();
    }

    @DeleteMapping("/{codigoHotel}")
    public ResponseEntity<Void> deleteHotelById(@PathVariable("codigoHotel") String codigoHotel) {
        service.deleteHotelById(codigoHotel);
        return ResponseEntity.accepted().build();
    }
}