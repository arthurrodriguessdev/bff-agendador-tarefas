package agendador.bffagendadortarefas.business.dto.response;

public record TokenDTOResponse(
        String accessToken,
        String refreshToken
){}