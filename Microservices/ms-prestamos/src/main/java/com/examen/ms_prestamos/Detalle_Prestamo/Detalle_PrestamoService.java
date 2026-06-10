package com.examen.ms_prestamos.Detalle_Prestamo;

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
public class Detalle_PrestamoService {

    private final Detalle_PrestamoRepository detalleRepository;
    private final Detalle_PrestamoMapper detalleMapper;
    private final LibroClient libroClient;

    public List<Detalle_PrestamoResponse> findByPrestamo(Long idPrestamo) {
        return detalleRepository.findByPrestamoIdPrestamo(idPrestamo)
                .stream()
                .map(detalleMapper::toResponse)
                .collect(Collectors.toList());
    }

    public Detalle_PrestamoResponse findById(Long id) {
        Detalle_Prestamo detalle = detalleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle no encontrado con id: " + id));
        return detalleMapper.toResponse(detalle);
    }

    public LibroResponse getLibroInfo(Long idLibro) {
        return libroClient.findById(idLibro);
    }

    public void delete(Long id) {
        detalleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle no encontrado con id: " + id));
        detalleRepository.deleteById(id);
    }
}
