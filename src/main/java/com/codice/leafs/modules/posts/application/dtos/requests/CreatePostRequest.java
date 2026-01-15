package com.codice.leafs.modules.posts.application.dtos.requests;

import org.hibernate.validator.constraints.Length;

public record CreatePostRequest(
        @Length(min = 1, message = "PV001: O conteúdo da postagem deve possuir ao menos um caractere!")
        @Length(max = 512, message = "PV002: O conteudo da postagem ultrapassa o limite de 512 caracteres!")
        String content
) {
}
