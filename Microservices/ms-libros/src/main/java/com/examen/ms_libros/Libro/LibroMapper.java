package com.examen.ms_libros.Libro;

import com.examen.ms_libros.Autor.Autor;
import com.examen.ms_libros.Categoria.Categoria;
import org.springframework.stereotype.Component;

@Component
public class LibroMapper {

    public Libro toEntity(LibroRequest request, Categoria categoria, Autor autor) {
        return Libro.builder()
                .titulo(request.titulo())
                .isbn(request.isbn())
                .anioPublicacion(request.anioPublicacion())
                .estado(request.estado())
                .categoria(categoria)
                .autor(autor)
                .stockTotal(request.stockTotal())
                .stockDisponible(request.stockDisponible())
                .build();
    }

    public LibroResponse toResponse(Libro libro) {
        return new LibroResponse(
                libro.getIdLibro(),
                libro.getTitulo(),
                libro.getIsbn(),
                libro.getAnioPublicacion(),
                libro.getEstado(),
                libro.getCategoria().getIdCategoria(),
                libro.getCategoria().getNombre(),
                libro.getAutor().getIdAutor(),
                libro.getAutor().getNombres(),
                libro.getAutor().getApellidos(),
                libro.getStockTotal(),
                libro.getStockDisponible()
        );
    }
}
