package com.examen.ms_categoria;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequest(
        @NotBlank(message = "Ingrese el código de categoría")
        String codigo_categoria,

        @NotBlank(message = "Ingrese la descripción")
        String descripcion
) {}