package agendador.bffagendadortarefas.infraestructure.client.config;

import feign.RequestInterceptor;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import agendador.bffagendadortarefas.business.utils.TokenUtil;

@Configuration
public class FeignConfig {
    @Bean
    public FeignError feignError(){
        return new FeignError();
    }

    @Bean
    public RequestInterceptor forwardAuthorization() {
        return requestTemplate -> {
            if(requestTemplate.headers().containsKey(HttpHeaders.AUTHORIZATION)){
                return;
            }

            if(!(RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attributes)){
                return;
            }

            HttpServletRequest request = attributes.getRequest();
            String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);

            if(authorization == null || authorization.isBlank()){
                Cookie[] cookies = request.getCookies(); // Pega todos os cookies armazenados no navegador
                if (cookies != null) {
                    for (Cookie cookie : cookies) {
                        if ((cookie.getName().equals("access_token"))
                                && cookie.getValue() != null
                                && !cookie.getValue().isBlank()) {
                            authorization = cookie.getValue();
                            break;
                        }
                    }
                }
            }

            if(authorization != null && !authorization.isBlank()) {
                authorization = TokenUtil.formatarToken(authorization);
                requestTemplate.header(HttpHeaders.AUTHORIZATION, authorization); // Adiciona o header armazenado no cookie na requisição pro feign client
            }
        };
    }
}