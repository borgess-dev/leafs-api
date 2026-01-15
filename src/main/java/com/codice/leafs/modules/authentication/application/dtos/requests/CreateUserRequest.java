package com.codice.leafs.modules.authentication.application.dtos.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotBlank(message = "O Nome é obrigatório!")
        @Size(max = 64, message = "O Nome ultrapassa o tamanho máximo de 64 caracteres!")
        String name,

        @NotBlank(message = "O Nome de Usuário é obrigatório!")
        @Size(max = 24, message = "O Nome de Usuário ultrapassa o tamanho máximo de 24 caracteres!")
        String username,

        @Email(message = "O E-mail enviado não possui formato válido!")
        @Size(max = 64, message = "O E-mail ultrapassa o tamanho máximo de 24 caracteres!")
        String email,

        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*#?&^()_\\-+=\\[\\]{};:'\",.<>\\/\\\\|~`]).+$",
                message = "A Senha deve conter ao menos 1 letra maiúscula, 1 minúscula, 1 número e 1 caractere especial"
        )
        @Size(
                max = 32, message = "A Senha ultrapassa o tamanho máximo de 32 caracteres!"
        )
        String password,

        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*#?&^()_\\-+=\\[\\]{};:'\",.<>\\/\\\\|~`]).+$",
                message = "A Senha deve conter ao menos 1 letra maiúscula, 1 minúscula, 1 número e 1 caractere especial"
        )
        @Size(
                max = 32, message = "A Senha ultrapassa o tamanho máximo de 32 caracteres!"
        )
        String confirmationPassword
) {
}
