package agendador.bffagendadortarefas.business;

import agendador.bffagendadortarefas.business.dto.request.LoginDTORequest;
import agendador.bffagendadortarefas.business.dto.response.TokenDTOResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminAuthenticationService {
    @Value("${admin.email}")
    private String emailAdmin;
    @Value("${admin.senha}")
    private String senhaAdmin;

    private final UsuarioService usuarioService;

    public TokenDTOResponse getToken(){
        return usuarioService.login(new LoginDTORequest(emailAdmin, senhaAdmin));
    }
}