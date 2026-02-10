package _DAM.Cine_V2.dto.request;

import jakarta.validation.constraints.Min;

public record EntradaRequestDTO(
        @Min(1) int fila,
        @Min(1) int asiento,
        Long funcionId) {
}
