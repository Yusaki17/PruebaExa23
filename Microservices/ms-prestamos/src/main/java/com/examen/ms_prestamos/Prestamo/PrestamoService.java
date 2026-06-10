package com.examen.ms_prestamos.Prestamo;

import com.examen.ms_prestamos.Detalle_Prestamo.Detalle_Prestamo;
import com.examen.ms_prestamos.Detalle_Prestamo.Detalle_PrestamoRepository;
import com.examen.ms_prestamos.Detalle_Prestamo.Detalle_PrestamoRequest;
import com.examen.ms_prestamos.Libro.LibroClient;
import com.examen.ms_prestamos.Libro.LibroResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final PrestamoMapper prestamoMapper;
    private final Detalle_PrestamoRepository detalleRepository;
    private final LibroClient libroClient;

    public List<PrestamoResponse> findAll() {
        return prestamoRepository.findAll()
                .stream()
                .map(prestamoMapper::toResponse)
                .collect(Collectors.toList());
    }

    public PrestamoResponse findById(Long id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prestamo no encontrado con id: " + id));
        return prestamoMapper.toResponse(prestamo);
    }

    public List<PrestamoResponse> findByEstado(String estado) {
        return prestamoRepository.findByEstado(estado)
                .stream()
                .map(prestamoMapper::toResponse)
                .collect(Collectors.toList());
    }

    public PrestamoResponse save(PrestamoRequest request) {
        Prestamo prestamo = prestamoMapper.toEntity(request);
        Prestamo savedPrestamo = prestamoRepository.save(prestamo);

        if (request.detalles() != null) {
            for (Detalle_PrestamoRequest detalleReq : request.detalles()) {
                LibroResponse libro = libroClient.findById(detalleReq.idLibro());
                log.info("Libro verificado: {} - stock disponible: {}", libro.titulo(), libro.stockDisponible());

                Detalle_Prestamo detalle = Detalle_Prestamo.builder()
                        .prestamo(savedPrestamo)
                        .idLibro(detalleReq.idLibro())
                        .cantidad(detalleReq.cantidad())
                        .build();
                detalleRepository.save(detalle);
                savedPrestamo.getDetalles().add(detalle);
            }
        }

        return prestamoMapper.toResponse(savedPrestamo);
    }

    public PrestamoResponse update(Long id, PrestamoRequest request) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prestamo no encontrado con id: " + id));
        prestamo.setFechaPrestamo(request.fechaPrestamo());
        prestamo.setFechaVencimiento(request.fechaVencimiento());
        prestamo.setEstado(request.estado());
        return prestamoMapper.toResponse(prestamoRepository.save(prestamo));
    }

    public PrestamoResponse updateEstado(Long id, String estado) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prestamo no encontrado con id: " + id));
        prestamo.setEstado(estado);
        return prestamoMapper.toResponse(prestamoRepository.save(prestamo));
    }

    public void delete(Long id) {
        prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prestamo no encontrado con id: " + id));
        prestamoRepository.deleteById(id);
    }
}