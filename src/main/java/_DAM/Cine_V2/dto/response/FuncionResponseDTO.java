package _DAM.Cine_V2.dto.response;

import java.time.LocalDateTime;

public record FuncionResponseDTO(
        Long id,
        LocalDateTime fechaHora,
        double precio,
        PeliculaResponseDTO pelicula,
        SalaResponseDTO sala) {
}
