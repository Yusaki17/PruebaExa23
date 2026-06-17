package com.examen.ms_categoria;

import lombok.Builder;

@Builder
public record CategoriaResponse(
        String codigo_categoria,
        String descripcion
) {}