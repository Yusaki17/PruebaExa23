package com.examen.ms_reservas.Reserva;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService reservaService;

    @GetMapping
    public ResponseEntity<List<ReservaResponse>> findAll() {
        return ResponseEntity.ok(reservaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.findById(id));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ReservaResponse>> findByEstado(@PathVariable String estado) {
        return ResponseEntity.ok(reservaService.findByEstado(estado));
    }

    @GetMapping("/libro/{idLibro}")
    public ResponseEntity<List<ReservaResponse>> findByIdLibro(@PathVariable Long idLibro) {
        return ResponseEntity.ok(reservaService.findByIdLibro(idLibro));
    }

    @PostMapping
    public ResponseEntity<ReservaResponse> save(@RequestBody ReservaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservaService.save(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaResponse> update(@PathVariable Long id, @RequestBody ReservaRequest request) {
        return ResponseEntity.ok(reservaService.update(id, request));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<ReservaResponse> updateEstado(@PathVariable Long id, @RequestParam String estado) {
        return ResponseEntity.ok(reservaService.updateEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}