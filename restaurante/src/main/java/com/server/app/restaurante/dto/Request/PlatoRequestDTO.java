package com.server.app.restaurante.dto.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlatoRequestDTO {

    private String nombre;

    private String descripcion;

    private Double precio;

    private Boolean disponible;
}