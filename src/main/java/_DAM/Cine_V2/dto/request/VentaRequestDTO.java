package _DAM.Cine_V2.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Set;

public record VentaRequestDTO(
        @NotBlank(message = "El método de pago es obligatorio") String metodoPago,
        Set<Long> entradaIds,
        @NotNull(message = "El usuario es obligatorio") Long usuarioId) {
}
