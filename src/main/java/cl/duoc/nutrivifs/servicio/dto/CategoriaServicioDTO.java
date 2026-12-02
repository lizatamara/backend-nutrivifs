package cl.duoc.nutrivifs.servicio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaServicioDTO(
        Long id,
        @NotBlank @Size(max = 30) String nombre) {
}