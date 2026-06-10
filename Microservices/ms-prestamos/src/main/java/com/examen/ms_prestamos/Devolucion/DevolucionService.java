package com.examen.ms_prestamos.Devolucion;

import com.examen.ms_prestamos.Prestamo.Prestamo;
import com.examen.ms_prestamos.Prestamo.PrestamoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DevolucionService {

    private final DevolucionRepository devolucionRepository;
    private final DevolucionMapper devolucionMapper;
    private final PrestamoRepository prestamoRepository;

    public List<DevolucionResponse> findAll() {
        return devolucionRepository.findAll()
                .stream()
                .map(devolucionMapper::toResponse)
                .collect(Collectors.toList());
    }

    public DevolucionResponse findById(Long id) {
        Devolucion devolucion = devolucionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Devolucion no encontrada con id: " + id));
        return devolucionMapper.toResponse(devolucion);
    }

    public DevolucionResponse findByPrestamo(Long idPrestamo) {
        Devolucion devolucion = devolucionRepository.findByPrestamoIdPrestamo(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Devolucion no encontrada para prestamo id: " + idPrestamo));
        return devolucionMapper.toResponse(devolucion);
    }

    public DevolucionResponse save(DevolucionRequest request) {
        Prestamo prestamo = prestamoRepository.findById(request.idPrestamo())
                .orElseThrow(() -> new RuntimeException("Prestamo no encontrado con id: " + request.idPrestamo()));

        // Determinar estado automáticamente si no se envía
        String estadoDevolucion = request.estado();
        if (estadoDevolucion == null || estadoDevolucion.isBlank()) {
            boolean atrasado = request.fechaDevolucion().isAfter(prestamo.getFechaVencimiento());
            estadoDevolucion = atrasado ? "ATRASADO" : "A_TIEMPO";
        }

        // Actualizar estado del préstamo
        prestamo.setEstado("DEVUELTO");
        prestamo.setFechaDevolucion(request.fechaDevolucion());
        prestamoRepository.save(prestamo);

        Devolucion devolucion = Devolucion.builder()
                .prestamo(prestamo)
                .fechaDevolucion(request.fechaDevolucion())
                .observacion(request.observacion())
                .estado(estadoDevolucion)
                .build();

        return devolucionMapper.toResponse(devolucionRepository.save(devolucion));
    }

    public void delete(Long id) {
        devolucionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Devolucion no encontrada con id: " + id));
        devolucionRepository.deleteById(id);
    }
}