package com.examen.ms_libros.Autor;

public record AutorResponse(
        Long idAutor,
        String nombres,
        String apellidos,
        String nacionalidad
) {
}
