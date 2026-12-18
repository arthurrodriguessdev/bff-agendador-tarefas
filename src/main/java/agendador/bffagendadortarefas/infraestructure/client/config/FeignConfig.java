package agendador.bffagendadortarefas.infraestructure.client.config;

import feign.RequestInterceptor;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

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
            String accessToken = request.getHeader(HttpHeaders.AUTHORIZATION);
            String refreshToken = request.getHeader("X-Refresh-Token");

            if(accessToken == null || accessToken.isBlank()){
                Cookie[] cookies = request.getCookies(); // Pega todos os cookies armazenados no navegador
                if (cookies != null) {
                    for (Cookie cookie : cookies) {
                        if ((cookie.getName().equals("access_token"))
                                && cookie.getValue() != null
                                && !cookie.getValue().isBlank()) {
                            accessToken = cookie.getValue();
                        }

                        if ((cookie.getName().equals("refresh_token"))
                                && cookie.getValue() != null
                                && !cookie.getValue().isBlank()) {
                            refreshToken = cookie.getValue();
                        }
                    }
                }
            }

            // Adicionando o accessToken e refreshToken para a requisição no feign client
            if(accessToken != null && !accessToken.isBlank()){
                requestTemplate.header(
                        HttpHeaders.AUTHORIZATION,
                        accessToken
                );
            }

            if(refreshToken != null && !refreshToken.isBlank()){
                requestTemplate.header(
                        "X-Refresh-Token",
                        refreshToken
                );
            }
        };
    }
}