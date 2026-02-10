package _DAM.Cine_V2.dto.response;

import java.util.Set;

public record UsuarioResponseDTO(
        Long id,
        String email,
        boolean enabled,
        Set<String> roles) {
}
