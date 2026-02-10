package _DAM.Cine_V2.dto.response;

import java.time.LocalDateTime;
import java.util.Set;

public record VentaResponseDTO(
        Long id,
        LocalDateTime fecha,
        double importeTotal,
        String metodoPago,
        String estado,
        Set<EntradaResponseDTO> entradas,
        UsuarioResponseDTO usuario) {
}
