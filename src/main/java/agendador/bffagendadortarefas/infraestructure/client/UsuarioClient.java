package agendador.bffagendadortarefas.infraestructure.client;

import agendador.bffagendadortarefas.business.dto.request.EnderecoDTORequest;
import agendador.bffagendadortarefas.business.dto.request.LoginDTORequest;
import agendador.bffagendadortarefas.business.dto.request.TelefoneDTORequest;
import agendador.bffagendadortarefas.business.dto.request.UsuarioDTORequest;
import agendador.bffagendadortarefas.business.dto.response.EnderecoDTOResponse;
import agendador.bffagendadortarefas.business.dto.response.TelefoneDTOResponse;
import agendador.bffagendadortarefas.business.dto.response.UsuarioDTOResponse;
import agendador.bffagendadortarefas.business.dto.response.ViaCepDTO;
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

    @PutMapping("/usuarios/enderecos/{id}")
    EnderecoDTOResponse atualizarDadosEndereco(@PathVariable Long id,
                                               @RequestBody EnderecoDTORequest enderecoDTO);

    @PutMapping("/usuarios/telefones/{id}")
    TelefoneDTOResponse atualizarDadosTelefone(@PathVariable Long id,
                                               @RequestBody TelefoneDTORequest telefoneDTO);

    @PostMapping("/usuarios/enderecos")
    EnderecoDTOResponse cadastrarEndereco(@RequestBody EnderecoDTORequest enderecoDTO);

    @PostMapping("/usuarios/telefones")
    TelefoneDTOResponse cadastrarTelefone(@RequestBody TelefoneDTORequest telefoneDTO);

    @PostMapping("/usuarios/login")
    String login(@RequestBody LoginDTORequest loginDTO);

    @GetMapping("/usuarios/enderecos/cep")
    ViaCepDTO buscarDadosCep(@RequestParam String cep);
}
