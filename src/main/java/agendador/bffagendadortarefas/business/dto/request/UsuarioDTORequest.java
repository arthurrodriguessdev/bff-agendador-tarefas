package agendador.bffagendadortarefas.business.dto.request;

public record UsuarioDTORequest(
        String nome,
        String email,
        String senha
){}