package com.examen.ms_prestamos.Detalle_Prestamo;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/detalles-prestamo")
@RequiredArgsConstructor
public class Detalle_PrestamoController {

    private final Detalle_PrestamoService detalleService;

    @GetMapping("/prestamo/{idPrestamo}")
    public ResponseEntity<List<Detalle_PrestamoResponse>> findByPrestamo(@PathVariable Long idPrestamo) {
        return ResponseEntity.ok(detalleService.findByPrestamo(idPrestamo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Detalle_PrestamoResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(detalleService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        detalleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}