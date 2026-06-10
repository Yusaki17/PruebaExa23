package com.examen.ms_prestamos.Devolucion;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/devoluciones")
@RequiredArgsConstructor
public class DevolucionController {

    private final DevolucionService devolucionService;

    @GetMapping
    public ResponseEntity<List<DevolucionResponse>> findAll() {
        return ResponseEntity.ok(devolucionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DevolucionResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(devolucionService.findById(id));
    }

    @GetMapping("/prestamo/{idPrestamo}")
    public ResponseEntity<DevolucionResponse> findByPrestamo(@PathVariable Long idPrestamo) {
        return ResponseEntity.ok(devolucionService.findByPrestamo(idPrestamo));
    }

    @PostMapping
    public ResponseEntity<DevolucionResponse> save(@RequestBody DevolucionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(devolucionService.save(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        devolucionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}