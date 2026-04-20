package org.example.testcrudmock.request;

import lombok.Builder;

@Builder
public record LoginRequest(
        String email,
        String senha
) {
}
