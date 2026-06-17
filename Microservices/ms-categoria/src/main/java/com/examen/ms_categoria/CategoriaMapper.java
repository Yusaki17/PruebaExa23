package com.examen.ms_categoria;

import org.springframework.stereotype.Service;

@Service
public class CategoriaMapper {

    public Categoria toCategoria(CategoriaRequest request) {
        return Categoria.builder()
                .codigo_categoria(request.codigo_categoria())
                .descripcion(request.descripcion())
                .build();
    }

    public CategoriaResponse toCategoriaResponse(Categoria categoria) {
        return CategoriaResponse.builder()
                .codigo_categoria(categoria.getCodigo_categoria())
                .descripcion(categoria.getDescripcion())
                .build();
    }
}