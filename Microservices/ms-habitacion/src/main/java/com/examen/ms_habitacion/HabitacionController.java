package com.examen.ms_habitacion;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/habitaciones")
@RequiredArgsConstructor
@Slf4j
public class HabitacionController {

    private final HabitacionService service;

    @PostMapping
    public ResponseEntity<String> createHabitacion(@Valid @RequestBody HabitacionRequest request) {
        return ResponseEntity.ok(service.createHabitacion(request));
    }

    @GetMapping("/{codigoHabitacion}")
    public ResponseEntity<HabitacionResponse> getHabitacionById(
            @PathVariable("codigoHabitacion") String codigoHabitacion) {
        return ResponseEntity.ok(service.getHabitacionById(codigoHabitacion));
    }

    @GetMapping
    public ResponseEntity<List<HabitacionResponse>> getHabitaciones() {
        return ResponseEntity.ok(service.getHabitaciones());
    }

    @PutMapping
    public ResponseEntity<Void> updateHabitacion(@Valid @RequestBody HabitacionRequest request) {
        service.updateHabitacion(request);
        return ResponseEntity.accepted().build();
    }

    @DeleteMapping("/{codigoHabitacion}")
    public ResponseEntity<Void> deleteHabitacionById(
            @PathVariable("codigoHabitacion") String codigoHabitacion) {
        service.deleteHabitacionById(codigoHabitacion);
        return ResponseEntity.accepted().build();
    }
}