package com.examen.ms_reservas.Historial_Reserva;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class Historial_ReservaService {

    private final Historial_ReservaRepository historialRepository;
    private final Historial_ReservaMapper historialMapper;

    public List<Historial_ReservaResponse> findAll() {
        return historialRepository.findAll()
                .stream()
                .map(historialMapper::toResponse)
                .collect(Collectors.toList());
    }

    public Historial_ReservaResponse findById(Long id) {
        Historial_Reserva historial = historialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historial no encontrado con id: " + id));
        return historialMapper.toResponse(historial);
    }

    public List<Historial_ReservaResponse> findByIdReserva(Long idReserva) {
        return historialRepository.findByReservaIdReserva(idReserva)
                .stream()
                .map(historialMapper::toResponse)
                .collect(Collectors.toList());
    }
}