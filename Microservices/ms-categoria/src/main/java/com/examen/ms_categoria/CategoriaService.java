package com.examen.ms_categoria;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoriaService {

    private final CategoriaRepository repository;
    private final CategoriaMapper mapper;

    public String createCategoria(CategoriaRequest request) {
        var categoria = mapper.toCategoria(request);
        var saved = repository.save(categoria);
        return saved.getCodigo_categoria();
    }

    public CategoriaResponse getCategoriaById(String codigoCategoria) {
        return repository
                .findById(codigoCategoria)
                .map(mapper::toCategoriaResponse)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Categoría con código %s no encontrada", codigoCategoria)));
    }

    public List<CategoriaResponse> getCategorias() {
        return repository
                .findAll().stream()
                .map(mapper::toCategoriaResponse)
                .toList();
    }

    public void updateCategoria(@Valid CategoriaRequest request) {
        Categoria existing = repository.findById(request.codigo_categoria())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        existing.setDescripcion(request.descripcion());
        repository.save(existing);
    }

    public void deleteCategoriaById(String codigoCategoria) {
        repository
                .findById(codigoCategoria)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Categoría con código %s no encontrada", codigoCategoria)));
        repository.deleteById(codigoCategoria);
    }
}