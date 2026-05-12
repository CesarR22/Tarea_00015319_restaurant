package com.server.app.restaurante.dto.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlatoResponseDTO {

    private Long id;

    private String nombre;

    private String descripcion;

    private Double precio;

    private Boolean disponible;
}