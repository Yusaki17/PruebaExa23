package com.examen.ms_reservas.Historial_Reserva;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Historial_ReservaRepository extends JpaRepository<Historial_Reserva, Long> {
    List<Historial_Reserva> findByReservaIdReserva(Long idReserva);
}