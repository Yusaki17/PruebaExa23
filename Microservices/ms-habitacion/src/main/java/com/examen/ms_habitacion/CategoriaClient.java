package com.examen.ms_habitacion;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-categoria")  // ✅ Sin url=
public interface CategoriaClient {

    @GetMapping("/api/v1/categorias/{codigoCategoria}")
    Object getCategoriaById(@PathVariable("codigoCategoria") String codigoCategoria);
}