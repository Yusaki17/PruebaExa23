package com.examen.ms_hotel;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelService {

    private final HotelRepository repository;
    private final HotelMapper mapper;

    public String createHotel(HotelRequest request) {
        var hotel = mapper.toHotel(request);
        var saved = repository.save(hotel);
        return saved.getCodigo_hotel();
    }

    public HotelResponse getHotelById(String codigoHotel) {
        return repository
                .findById(codigoHotel)
                .map(mapper::toHotelResponse)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Hotel con código %s no encontrado", codigoHotel)));
    }

    public List<HotelResponse> getHoteles() {
        return repository
                .findAll().stream()
                .map(mapper::toHotelResponse)
                .toList();
    }

    public void updateHotel(@Valid HotelRequest request) {
        Hotel existing = repository.findById(request.codigo_hotel())
                .orElseThrow(() -> new RuntimeException("Hotel no encontrado"));
        existing.setDescripcion(request.descripcion());
        existing.setCod_ciudad(request.cod_ciudad());
        repository.save(existing);
    }

    public void deleteHotelById(String codigoHotel) {
        repository
                .findById(codigoHotel)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Hotel con código %s no encontrado", codigoHotel)));
        repository.deleteById(codigoHotel);
    }
}