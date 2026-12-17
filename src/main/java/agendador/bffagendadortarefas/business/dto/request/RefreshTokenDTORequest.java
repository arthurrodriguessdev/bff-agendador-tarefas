package agendador.bffagendadortarefas.business.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RefreshTokenDTORequest(
        @NotBlank(message = "O refresh token não pode estar em branco.")
        String refreshToken
) {}