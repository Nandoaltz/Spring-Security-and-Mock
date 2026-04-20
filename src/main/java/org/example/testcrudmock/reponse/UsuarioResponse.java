package org.example.testcrudmock.reponse;

import lombok.Builder;

@Builder
public record UsuarioResponse(
        Long id,
        String nome,
        String email
) {
}
