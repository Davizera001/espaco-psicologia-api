package br.edu.ifba.espacopsicologiaapi.client;

import br.edu.ifba.espacopsicologiaapi.dto.UsuarioPostRequestDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Slf4j
public class SpringClient {

    public static void main(String[] args) {
        WebClient webClient = WebClient.builder()
                .baseUrl("http://localhost:8080/usuarios")
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();

        // 1. Consumo POST (/save)
        UsuarioPostRequestDto novoUsuario = new UsuarioPostRequestDto();
        novoUsuario.setNome("Joao Silva");
        novoUsuario.setEmail("joao@email.com");
        novoUsuario.setSenha("123456");
        novoUsuario.setStatus("Ativo");

        String postResponse = webClient.post()
                .uri("/save")
                .body(Mono.just(novoUsuario), UsuarioPostRequestDto.class)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        log.info("Resposta POST /save: {}", postResponse);

        // 2. Consumo GET paginado (/findall)
        String getResponse = webClient.get()
                .uri("/findall?size=3&page=0")
                .retrieve()
                .bodyToMono(String.class)
                .block();

        log.info("Resposta GET /findall: {}", getResponse);
    }
}