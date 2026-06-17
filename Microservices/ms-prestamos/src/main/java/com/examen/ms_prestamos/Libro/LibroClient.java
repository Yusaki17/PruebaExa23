package com.examen.ms_prestamos.Libro;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-libros", path = "/api/v1/libros")
public interface LibroClient {

    @GetMapping("/{id}")
    LibroResponse findById(@PathVariable("id") Long id);

    @GetMapping("/isbn/{isbn}")
    LibroResponse findByIsbn(@PathVariable("isbn") String isbn);
}
