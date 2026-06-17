package com.examen.ms_habitacion;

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
@Table(name = "habitaciones")
public class Habitacion {

    @Id
    @Column(length = 100)
    private String codigo_habitacion;

    @Column(length = 100)
    private String codigo_hotel;       // FK lógica → ms-hotel

    @Column(length = 100)
    private String codigo_categoria;   // FK lógica → ms-categoria

    @Column(length = 100)
    private String nro_habitacion;

    private Integer capacidad_maxima;
}