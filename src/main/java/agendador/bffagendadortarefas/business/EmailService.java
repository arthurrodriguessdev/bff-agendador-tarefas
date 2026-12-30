package agendador.bffagendadortarefas.business;

import agendador.bffagendadortarefas.business.utils.TokenUtil;
import agendador.bffagendadortarefas.infraestructure.client.TarefaClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {
    private final TarefaClient tarefaClient;
    private final AdminAuthenticationService authenticationServiceAdmin;

    // @Scheduled(cron = "${cron.notificacao}")
    @Scheduled(fixedDelay = 10000)
    public void enviarEmail(){
        String formattedToken = TokenUtil.formatarToken(authenticationServiceAdmin.getToken().accessToken());
        tarefaClient.notificarProximasTarefas(formattedToken);
    }
}