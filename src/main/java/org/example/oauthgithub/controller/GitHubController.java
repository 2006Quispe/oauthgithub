package org.example.oauthgithub.controller;

import org.example.oauthgithub.dto.RepositorioDTO;
import org.example.oauthgithub.model.Usuario;
import org.example.oauthgithub.service.GitHubApiService;
import org.example.oauthgithub.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/github")
public class GitHubController {

    private final GitHubApiService gitHubApiService;
    private final UsuarioService usuarioService;

    public GitHubController(GitHubApiService gitHubApiService, UsuarioService usuarioService) {
        this.gitHubApiService = gitHubApiService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/repositorios")
    public ResponseEntity<List<RepositorioDTO>> obtenerRepositorios(Authentication authentication) {
        try {
            OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
            String githubId = String.valueOf(oAuth2User.getAttributes().get("id"));

            Usuario usuario = usuarioService.obtenerUsuarioPorGithubId(githubId);
            List<RepositorioDTO> repositorios = gitHubApiService.obtenerRepositorios(usuario.getAccessToken());

            return ResponseEntity.ok(repositorios);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/repositorio/{nombre}")
    public ResponseEntity<RepositorioDTO> obtenerRepositorioPorNombre(
            @PathVariable String nombre,
            Authentication authentication) {
        try {
            OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
            String githubId = String.valueOf(oAuth2User.getAttributes().get("id"));
            String username = (String) oAuth2User.getAttributes().get("login");

            Usuario usuario = usuarioService.obtenerUsuarioPorGithubId(githubId);
            RepositorioDTO repositorio = gitHubApiService.obtenerRepositorioPorNombre(
                    username, nombre, usuario.getAccessToken());

            return ResponseEntity.ok(repositorio);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
}