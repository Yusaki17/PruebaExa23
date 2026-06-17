package com.examen.ms_habitacion;

import com.examen.ms_habitacion.CategoriaClient;
import com.examen.ms_habitacion.HotelClient;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class HabitacionService {

    private final HabitacionRepository repository;
    private final HabitacionMapper mapper;
    private final HotelClient hotelClient;
    private final CategoriaClient categoriaClient;

    public String createHabitacion(HabitacionRequest request) {
        // Validar que el hotel existe en ms-hotel
        hotelClient.getHotelById(request.codigo_hotel());

        // Validar que la categoría existe en ms-categoria
        categoriaClient.getCategoriaById(request.codigo_categoria());

        var habitacion = mapper.toHabitacion(request);
        var saved = repository.save(habitacion);
        return saved.getCodigo_habitacion();
    }

    public HabitacionResponse getHabitacionById(String codigoHabitacion) {
        return repository
                .findById(codigoHabitacion)
                .map(mapper::toHabitacionResponse)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Habitación con código %s no encontrada", codigoHabitacion)));
    }

    public List<HabitacionResponse> getHabitaciones() {
        return repository
                .findAll().stream()
                .map(mapper::toHabitacionResponse)
                .toList();
    }

    public void updateHabitacion(@Valid HabitacionRequest request) {
        // Validar dependencias antes de actualizar
        hotelClient.getHotelById(request.codigo_hotel());
        categoriaClient.getCategoriaById(request.codigo_categoria());

        Habitacion existing = repository.findById(request.codigo_habitacion())
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada"));

        existing.setCodigo_hotel(request.codigo_hotel());
        existing.setCodigo_categoria(request.codigo_categoria());
        existing.setNro_habitacion(request.nro_habitacion());
        existing.setCapacidad_maxima(request.capacidad_maxima());
        repository.save(existing);
    }

    public void deleteHabitacionById(String codigoHabitacion) {
        repository
                .findById(codigoHabitacion)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Habitación con código %s no encontrada", codigoHabitacion)));
        repository.deleteById(codigoHabitacion);
    }
}