package com.examen.ms_reservas.Historial_Reserva;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/historial-reservas")
@RequiredArgsConstructor
public class Historial_ReservaController {

    private final Historial_ReservaService historialService;

    @GetMapping
    public ResponseEntity<List<Historial_ReservaResponse>> findAll() {
        return ResponseEntity.ok(historialService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Historial_ReservaResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(historialService.findById(id));
    }

    @GetMapping("/reserva/{idReserva}")
    public ResponseEntity<List<Historial_ReservaResponse>> findByIdReserva(@PathVariable Long idReserva) {
        return ResponseEntity.ok(historialService.findByIdReserva(idReserva));
    }
}