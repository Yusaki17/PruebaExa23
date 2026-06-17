package com.examen.ms_categoria;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "categorias")
public class Categoria {
    @Id
    @Column(length = 100)
    private String codigo_categoria;

    @Column(length = 100)
    private String descripcion;
}