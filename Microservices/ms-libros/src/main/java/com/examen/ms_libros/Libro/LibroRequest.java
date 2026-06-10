package com.examen.ms_libros.Libro;

public record LibroRequest(
        String titulo,
        String isbn,
        Integer anioPublicacion,
        String estado,
        Long idCategoria,
        Long idAutor,
        Integer stockTotal,
        Integer stockDisponible
) {
}
