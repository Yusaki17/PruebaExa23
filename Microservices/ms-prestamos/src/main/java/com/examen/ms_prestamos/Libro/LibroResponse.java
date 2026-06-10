package com.examen.ms_prestamos.Libro;

public record LibroResponse(
        Long idLibro,
        String titulo,
        String isbn,
        Integer anioPublicacion,
        String estado,
        Long idCategoria,
        String nombreCategoria,
        Long idAutor,
        String nombresAutor,
        String apellidosAutor,
        Integer stockTotal,
        Integer stockDisponible
) {
}

