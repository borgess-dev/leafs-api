package com.codice.leafs.modules.authentication.application.dtos.requests;

import jakarta.validation.constraints.Size;

public record SignInRequest(

        @Size(
                max = 64, message = "Credenciais inválidas!"
        )
        String login,

        @Size(
                max = 32, message = "Credenciais inválidas!"
        )
        String password
) {
}
