package _DAM.Cine_V2.dto.response;

import java.util.Set;

public record PeliculaResponseDTO(
        Long id,
        String titulo,
        int duracion,
        int edadMinima,
        DirectorResponseDTO director,
        Set<ActorResponseDTO> actores) {
}
