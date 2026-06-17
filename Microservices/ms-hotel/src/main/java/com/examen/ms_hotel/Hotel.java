package com.examen.ms_hotel;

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
@Table(name = "hoteles")
public class Hotel {
    @Id
    @Column(length = 100)
    private String codigo_hotel;

    @Column(length = 100)
    private String descripcion;

    @Column(length = 100)
    private String cod_ciudad;
}