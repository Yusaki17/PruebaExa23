package com.examen.ms_libros.Autor;

import org.springframework.stereotype.Component;

@Component
public class AutorMapper {

    public Autor toEntity(AutorRequest request) {
        return Autor.builder()
                .nombres(request.nombres())
                .apellidos(request.apellidos())
                .nacionalidad(request.nacionalidad())
                .build();
    }

    public AutorResponse toResponse(Autor autor) {
        return new AutorResponse(
                autor.getIdAutor(),
                autor.getNombres(),
                autor.getApellidos(),
                autor.getNacionalidad()
        );
    }
}