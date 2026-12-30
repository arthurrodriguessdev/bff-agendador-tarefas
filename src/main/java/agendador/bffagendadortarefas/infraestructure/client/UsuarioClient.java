package agendador.bffagendadortarefas.infraestructure.client;

import agendador.bffagendadortarefas.business.dto.request.*;
import agendador.bffagendadortarefas.business.dto.response.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${spring.client.url.usuario}")
public interface UsuarioClient {
    @GetMapping("/usuarios")
    UsuarioDTOResponse buscarUsuarioPorEmail(@RequestParam("email") String email);

    @PostMapping("/usuarios")
    UsuarioDTOResponse salvarUsuario(@RequestBody UsuarioDTORequest usuarioDto);

    @GetMapping("/usuarios/{id}")
    UsuarioDTOResponse buscarUsuario(@PathVariable Long id);

    @DeleteMapping("/usuarios/{id}")
    void deletarUsuario(@PathVariable Long id);

    @PutMapping("/usuarios/{id}")
    UsuarioDTOResponse atualizarDadosUsuario(@PathVariable Long id,
                                             @RequestBody UsuarioDTORequest usuarioDto);

    @PostMapping("/usuarios/login")
    TokenDTOResponse login(@RequestBody LoginDTORequest loginDTO);

    @PostMapping("/usuarios/auth/refresh")
    TokenDTOResponse refreshToken(@RequestBody RefreshTokenDTORequest refreshTokenDTORequest);

    @GetMapping("/usuarios/auth/validate")
    ValidateAuthenticationDTOResponse validateAuthentication();
}
