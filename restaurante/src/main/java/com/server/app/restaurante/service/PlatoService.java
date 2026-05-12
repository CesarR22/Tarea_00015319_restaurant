package com.server.app.restaurante.service;

import com.server.app.restaurante.dto.Request.PlatoRequestDTO;
import com.server.app.restaurante.dto.Response.PlatoResponseDTO;

import java.util.List;

public interface PlatoService {

    PlatoResponseDTO createPlato(PlatoRequestDTO platoRequestDTO);

    List<PlatoResponseDTO> getAllPlatos();

    PlatoResponseDTO getPlatoById(Long id);

    PlatoResponseDTO updatePlato(Long id, PlatoRequestDTO platoRequestDTO);

    PlatoResponseDTO deletePlato(Long id);
}