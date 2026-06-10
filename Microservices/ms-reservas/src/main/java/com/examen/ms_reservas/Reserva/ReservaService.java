package com.examen.ms_reservas.Reserva;

import com.examen.ms_reservas.Historial_Reserva.Historial_Reserva;
import com.examen.ms_reservas.Historial_Reserva.Historial_ReservaRepository;
import com.examen.ms_reservas.Libro.LibroClient;
import com.examen.ms_reservas.Libro.LibroResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final ReservaMapper reservaMapper;
    private final Historial_ReservaRepository historialRepository;
    private final LibroClient libroClient;

    public List<ReservaResponse> findAll() {
        return reservaRepository.findAll()
                .stream()
                .map(reservaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ReservaResponse findById(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada con id: " + id));
        return reservaMapper.toResponse(reserva);
    }

    public List<ReservaResponse> findByEstado(String estado) {
        return reservaRepository.findByEstado(estado)
                .stream()
                .map(reservaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<ReservaResponse> findByIdLibro(Long idLibro) {
        return reservaRepository.findByIdLibro(idLibro)
                .stream()
                .map(reservaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ReservaResponse save(ReservaRequest request) {
        LibroResponse libro = libroClient.findById(request.idLibro());
        log.info("Libro verificado: {} - stock disponible: {}", libro.titulo(), libro.stockDisponible());

        Reserva reserva = reservaMapper.toEntity(request);
        return reservaMapper.toResponse(reservaRepository.save(reserva));
    }

    public ReservaResponse update(Long id, ReservaRequest request) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada con id: " + id));

        reserva.setIdLibro(request.idLibro());
        reserva.setFechaReserva(request.fechaReserva());
        reserva.setFechaExpiracion(request.fechaExpiracion());
        reserva.setEstado(request.estado());

        return reservaMapper.toResponse(reservaRepository.save(reserva));
    }

    public ReservaResponse updateEstado(Long id, String nuevoEstado) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada con id: " + id));

        String estadoAnterior = reserva.getEstado();
        reserva.setEstado(nuevoEstado);
        Reserva savedReserva = reservaRepository.save(reserva);

        Historial_Reserva historial = Historial_Reserva.builder()
                .reserva(savedReserva)
                .estadoAnterior(estadoAnterior)
                .estadoNuevo(nuevoEstado)
                .fechaCambio(LocalDate.now())
                .observacion("Cambio de estado de " + estadoAnterior + " a " + nuevoEstado)
                .build();
        historialRepository.save(historial);
        savedReserva.getHistorial().add(historial);

        log.info("Estado de reserva {} actualizado: {} -> {}", id, estadoAnterior, nuevoEstado);
        return reservaMapper.toResponse(savedReserva);
    }

    public void delete(Long id) {
        reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada con id: " + id));
        reservaRepository.deleteById(id);
    }
}