package com.server.app.restaurante.controller;

import com.server.app.restaurante.dto.Request.PlatoRequestDTO;
import com.server.app.restaurante.dto.Response.PlatoResponseDTO;
import com.server.app.restaurante.service.PlatoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/platos")
@RequiredArgsConstructor
public class PlatoController {

    private final PlatoService platoService;

    @PostMapping
    public ResponseEntity<PlatoResponseDTO> createPlato(@RequestBody PlatoRequestDTO platoRequestDTO) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(platoService.createPlato(platoRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<PlatoResponseDTO>> getAllPlatos() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(platoService.getAllPlatos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatoResponseDTO> getPlatoById(@PathVariable Long id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(platoService.getPlatoById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlatoResponseDTO> updatePlato(
            @PathVariable Long id,
            @RequestBody PlatoRequestDTO platoRequestDTO
    ) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(platoService.updatePlato(id, platoRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PlatoResponseDTO> deletePlato(@PathVariable Long id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(platoService.deletePlato(id));
    }
}
