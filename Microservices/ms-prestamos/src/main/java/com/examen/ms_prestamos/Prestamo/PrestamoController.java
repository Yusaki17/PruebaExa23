package com.examen.ms_prestamos.Prestamo;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/prestamos")
@RequiredArgsConstructor
public class PrestamoController {

    private final PrestamoService prestamoService;

    @GetMapping
    public ResponseEntity<List<PrestamoResponse>> findAll() {
        return ResponseEntity.ok(prestamoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrestamoResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(prestamoService.findById(id));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<PrestamoResponse>> findByEstado(@PathVariable String estado) {
        return ResponseEntity.ok(prestamoService.findByEstado(estado));
    }

    @PostMapping
    public ResponseEntity<PrestamoResponse> save(@RequestBody PrestamoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(prestamoService.save(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PrestamoResponse> update(@PathVariable Long id, @RequestBody PrestamoRequest request) {
        return ResponseEntity.ok(prestamoService.update(id, request));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<PrestamoResponse> updateEstado(@PathVariable Long id, @RequestParam String estado) {
        return ResponseEntity.ok(prestamoService.updateEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        prestamoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}