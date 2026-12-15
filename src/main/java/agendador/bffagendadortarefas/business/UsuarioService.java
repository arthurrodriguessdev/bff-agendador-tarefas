package agendador.bffagendadortarefas.business;

import agendador.bffagendadortarefas.business.dto.request.EnderecoDTORequest;
import agendador.bffagendadortarefas.business.dto.request.LoginDTORequest;
import agendador.bffagendadortarefas.business.dto.request.TelefoneDTORequest;
import agendador.bffagendadortarefas.business.dto.request.UsuarioDTORequest;
import agendador.bffagendadortarefas.business.dto.response.*;
import agendador.bffagendadortarefas.infraestructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

    public UsuarioDTOResponse atualizarDadosUsuario(UsuarioDTORequest dto, Long id){
        return usuarioClient.atualizarDadosUsuario(id, dto);
    }

    public EnderecoDTOResponse atualizarDadosEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO){
        return usuarioClient.atualizarDadosEndereco(idEndereco, enderecoDTO);
    }

    public TelefoneDTOResponse atualizarDadosTelefone(Long idTelefone, TelefoneDTORequest telefoneDTO){
        return usuarioClient.atualizarDadosTelefone(idTelefone, telefoneDTO);
    }

    public EnderecoDTOResponse cadastrarEndereco(EnderecoDTORequest enderecoDTO){
        return usuarioClient.cadastrarEndereco(enderecoDTO);
    }

    public TelefoneDTOResponse cadastrarTelefone(TelefoneDTORequest telefoneDTO){
       return usuarioClient.cadastrarTelefone(telefoneDTO);
    }

    public TokenDTO login(LoginDTORequest loginDTO){
        String token = usuarioClient.login(loginDTO);
        return new TokenDTO(token);
    }

    public ViaCepDTO buscarDadosCep(String cep){
        return usuarioClient.buscarDadosCep(cep);
    }
}