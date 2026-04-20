package org.example.testcrudmock.request;

import lombok.Builder;
import org.example.testcrudmock.entity.Roles;

@Builder
public record UsuarioRequest(
        String nome,
        String email,
        String senha,
        Roles roles
) {
}
