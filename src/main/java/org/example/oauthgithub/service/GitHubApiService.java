package org.example.oauthgithub.service;

import org.example.oauthgithub.dto.RepositorioDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class GitHubApiService {

    private final WebClient webClient;

    public GitHubApiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("https://api.github.com")
                .build();
    }

    public List<RepositorioDTO> obtenerRepositorios(String accessToken) {
        return webClient.get()
                .uri("/user/repos?sort=updated&per_page=100")
                .header("Authorization", "Bearer " + accessToken)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<RepositorioDTO>>() {})
                .block();
    }

    public RepositorioDTO obtenerRepositorioPorNombre(String username, String nombreRepo, String accessToken) {
        return webClient.get()
                .uri("/repos/" + username + "/" + nombreRepo)
                .header("Authorization", "Bearer " + accessToken)
                .retrieve()
                .bodyToMono(RepositorioDTO.class)
                .block();
    }
}