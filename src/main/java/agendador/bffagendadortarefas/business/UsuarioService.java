package agendador.bffagendadortarefas.business;

import agendador.bffagendadortarefas.business.dto.request.*;
import agendador.bffagendadortarefas.business.dto.response.*;
import agendador.bffagendadortarefas.infraestructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioClient usuarioClient;

    public UsuarioDTOResponse salvarUsuario(UsuarioDTORequest usuarioDTO){
        return usuarioClient.salvarUsuario(usuarioDTO);
    }

    public UsuarioDTOResponse buscarUsuario(Long id){
        return usuarioClient.buscarUsuario(id);
    }

    public UsuarioDTOResponse buscarUsuarioPorEmail(String email){
        return usuarioClient.buscarUsuarioPorEmail(email);
    }

    public void deletarUsuario(Long id){
       usuarioClient.deletarUsuario(id);
    }

    public UsuarioDTOResponse atualizarDadosUsuario(UsuarioDTORequest usuarioDTORequest, Long id){
        return usuarioClient.atualizarDadosUsuario(id, usuarioDTORequest);
    }

    public TokenDTOResponse login(LoginDTORequest loginDTO){
        return usuarioClient.login(loginDTO);
    }

    public TokenDTOResponse refreshToken(RefreshTokenDTORequest refreshTokenDTORequest){
        return usuarioClient.refreshToken(refreshTokenDTORequest);
    }

    public ValidateAuthenticationDTOResponse validateAuthentication(){
        return usuarioClient.validateAuthentication();
    }

    public ResponseCookie criarCookieAccessToken(String accessToken){
        return ResponseCookie.from("access_token", accessToken)
                .httpOnly(true)
                .secure(false)
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofMinutes(10))
                .build();
    }

    public ResponseCookie criarCookieRefreshToken(String refreshToken) {
        return ResponseCookie.from("refresh_token", refreshToken)
                .httpOnly(true)
                .secure(false)
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofDays(7))
                .build();
    }
}