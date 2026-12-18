package agendador.bffagendadortarefas.business.dto.response;

public record ValidateAuthenticationDTOResponse(
        boolean authenticated,
        String accessToken,
        String refreshToken
){}