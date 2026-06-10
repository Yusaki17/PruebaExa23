package com.examen.ms_libros.Libro;

import com.examen.ms_libros.Autor.Autor;
import com.examen.ms_libros.Autor.AutorRepository;
import com.examen.ms_libros.Categoria.Categoria;
import com.examen.ms_libros.Categoria.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class LibroService {

    private final LibroRepository libroRepository;
    private final LibroMapper libroMapper;
    private final CategoriaRepository categoriaRepository;
    private final AutorRepository autorRepository;

    public List<LibroResponse> findAll() {
        return libroRepository.findAll()
                .stream()
                .map(libroMapper::toResponse)
                .collect(Collectors.toList());
    }

    public LibroResponse findById(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + id));
        return libroMapper.toResponse(libro);
    }

    public LibroResponse findByIsbn(String isbn) {
        Libro libro = libroRepository.findByIsbn(isbn)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con isbn: " + isbn));
        return libroMapper.toResponse(libro);
    }

    public LibroResponse save(LibroRequest request) {
        Categoria categoria = categoriaRepository.findById(request.idCategoria())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada con id: " + request.idCategoria()));
        Autor autor = autorRepository.findById(request.idAutor())
                .orElseThrow(() -> new RuntimeException("Autor no encontrado con id: " + request.idAutor()));
        Libro libro = libroMapper.toEntity(request, categoria, autor);
        return libroMapper.toResponse(libroRepository.save(libro));
    }

    public LibroResponse update(Long id, LibroRequest request) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + id));
        Categoria categoria = categoriaRepository.findById(request.idCategoria())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada con id: " + request.idCategoria()));
        Autor autor = autorRepository.findById(request.idAutor())
                .orElseThrow(() -> new RuntimeException("Autor no encontrado con id: " + request.idAutor()));
        libro.setTitulo(request.titulo());
        libro.setIsbn(request.isbn());
        libro.setAnioPublicacion(request.anioPublicacion());
        libro.setEstado(request.estado());
        libro.setCategoria(categoria);
        libro.setAutor(autor);
        libro.setStockTotal(request.stockTotal());
        libro.setStockDisponible(request.stockDisponible());
        return libroMapper.toResponse(libroRepository.save(libro));
    }

    public void delete(Long id) {
        libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + id));
        libroRepository.deleteById(id);
    }
}
