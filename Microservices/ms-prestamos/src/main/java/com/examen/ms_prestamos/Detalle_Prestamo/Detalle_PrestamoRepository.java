package com.examen.ms_prestamos.Detalle_Prestamo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Detalle_PrestamoRepository extends JpaRepository<Detalle_Prestamo, Long> {
    List<Detalle_Prestamo> findByPrestamoIdPrestamo(Long idPrestamo);
}