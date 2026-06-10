package com.examen.ms_libros.Autor;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AutorService {

    private final AutorRepository autorRepository;
    private final AutorMapper autorMapper;

    public List<AutorResponse> findAll() {
        return autorRepository.findAll()
                .stream()
                .map(autorMapper::toResponse)
                .collect(Collectors.toList());
    }

    public AutorResponse findById(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado con id: " + id));
        return autorMapper.toResponse(autor);
    }

    public AutorResponse save(AutorRequest request) {
        Autor autor = autorMapper.toEntity(request);
        return autorMapper.toResponse(autorRepository.save(autor));
    }

    public AutorResponse update(Long id, AutorRequest request) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado con id: " + id));
        autor.setNombres(request.nombres());
        autor.setApellidos(request.apellidos());
        autor.setNacionalidad(request.nacionalidad());
        return autorMapper.toResponse(autorRepository.save(autor));
    }

    public void delete(Long id) {
        autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado con id: " + id));
        autorRepository.deleteById(id);
    }
}
