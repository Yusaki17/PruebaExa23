package com.examen.ms_prestamos.Detalle_Prestamo;

import com.examen.ms_prestamos.Prestamo.Prestamo;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "detalle_prestamo")
public class Detalle_Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    @JsonBackReference
    private Long idDetalle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_prestamo", nullable = false)
    private Prestamo prestamo;

    @Column(name = "id_libro", nullable = false)
    private Long idLibro;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;
}
