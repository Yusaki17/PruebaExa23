package com.examen.ms_categoria;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias")
@RequiredArgsConstructor
@Slf4j
public class CategoriaController {

    private final CategoriaService service;

    @PostMapping
    public ResponseEntity<String> createCategoria(@Valid @RequestBody CategoriaRequest request) {
        return ResponseEntity.ok(service.createCategoria(request));
    }

    @GetMapping("/{codigoCategoria}")
    public ResponseEntity<CategoriaResponse> getCategoriaById(@PathVariable("codigoCategoria") String codigoCategoria) {
        return ResponseEntity.ok(service.getCategoriaById(codigoCategoria));
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponse>> getCategorias() {
        return ResponseEntity.ok(service.getCategorias());
    }

    @PutMapping
    public ResponseEntity<Void> updateCategoria(@Valid @RequestBody CategoriaRequest request) {
        service.updateCategoria(request);
        return ResponseEntity.accepted().build();
    }

    @DeleteMapping("/{codigoCategoria}")
    public ResponseEntity<Void> deleteCategoriaById(@PathVariable("codigoCategoria") String codigoCategoria) {
        service.deleteCategoriaById(codigoCategoria);
        return ResponseEntity.accepted().build();
    }
}