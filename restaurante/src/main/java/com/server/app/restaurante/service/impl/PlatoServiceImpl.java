package com.server.app.restaurante.service.impl;

import com.server.app.restaurante.dto.Request.PlatoRequestDTO;
import com.server.app.restaurante.dto.Response.PlatoResponseDTO;
import com.server.app.restaurante.entity.Plato;
import com.server.app.restaurante.repository.PlatoRepository;
import com.server.app.restaurante.service.PlatoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlatoServiceImpl implements PlatoService {

    private final PlatoRepository platoRepository;

    @Override
    public PlatoResponseDTO createPlato(PlatoRequestDTO platoRequestDTO) {
        Plato plato = new Plato();

        plato.setNombre(platoRequestDTO.getNombre());
        plato.setDescripcion(platoRequestDTO.getDescripcion());
        plato.setPrecio(platoRequestDTO.getPrecio());
        plato.setDisponible(platoRequestDTO.getDisponible());

        Plato savedPlato = platoRepository.save(plato);

        return convertToResponseDTO(savedPlato);
    }

    @Override
    public List<PlatoResponseDTO> getAllPlatos() {
        return platoRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public PlatoResponseDTO getPlatoById(Long id) {
        Plato plato = platoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato not found"));

        return convertToResponseDTO(plato);
    }

    @Override
    public PlatoResponseDTO updatePlato(Long id, PlatoRequestDTO platoRequestDTO) {
        Plato existPlato = platoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato not found"));

        existPlato.setNombre(platoRequestDTO.getNombre());
        existPlato.setDescripcion(platoRequestDTO.getDescripcion());
        existPlato.setPrecio(platoRequestDTO.getPrecio());
        existPlato.setDisponible(platoRequestDTO.getDisponible());

        Plato updatedPlato = platoRepository.save(existPlato);

        return convertToResponseDTO(updatedPlato);
    }

    @Override
    public PlatoResponseDTO deletePlato(Long id) {
        Plato existPlato = platoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato not found"));

        platoRepository.deleteById(id);

        return convertToResponseDTO(existPlato);
    }

    private PlatoResponseDTO convertToResponseDTO(Plato plato) {
        PlatoResponseDTO platoResponseDTO = new PlatoResponseDTO();

        platoResponseDTO.setId(plato.getId());
        platoResponseDTO.setNombre(plato.getNombre());
        platoResponseDTO.setDescripcion(plato.getDescripcion());
        platoResponseDTO.setPrecio(plato.getPrecio());
        platoResponseDTO.setDisponible(plato.getDisponible());

        return platoResponseDTO;
    }
}
