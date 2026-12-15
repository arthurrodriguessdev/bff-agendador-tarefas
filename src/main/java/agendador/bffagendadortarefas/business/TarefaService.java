package agendador.bffagendadortarefas.business;

import agendador.bffagendadortarefas.business.dto.request.TarefaDTORequest;
import agendador.bffagendadortarefas.business.dto.response.TarefaDTOResponse;
import agendador.bffagendadortarefas.infraestructure.client.TarefaClient;
import agendador.bffagendadortarefas.infraestructure.enums.StatusNotificacaoEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@RequiredArgsConstructor
@Service
public class TarefaService {
    private final TarefaClient tarefaClient;

    public TarefaDTOResponse adicionarTarefa(TarefaDTORequest tarefaDTO){
        return tarefaClient.adicionarTarefa(tarefaDTO);
    }

    public List<TarefaDTOResponse> buscarTarefasPorEmail(){
        return tarefaClient.buscarTarefasPorEmail();
    }

    public List<TarefaDTOResponse> buscarTarefasPorIntervaloDatas(
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicio,
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFim){
        return tarefaClient.buscarTarefasPorIntervaloDatas(dataInicio, dataFim);
    }

    public void deletarTarefa(Long id){
        tarefaClient.deletarTarefa(id);
    }

    public TarefaDTOResponse atualizarDadosTarefa(TarefaDTORequest tarefaDTO, Long id){
        return tarefaClient.atualizarDadosTarefa(tarefaDTO, id);
    }

    public TarefaDTOResponse atualizarStatusTarefa(StatusNotificacaoEnum status, Long id){
        return tarefaClient.atualizarStatusTarefa(status, id);
    }

    public TarefaDTOResponse gerarTarefaAI(String prompt){
        return tarefaClient.gerarTarefaAI(prompt);
    }
}