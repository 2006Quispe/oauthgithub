package org.example.oauthgithub.service;

import org.example.oauthgithub.dto.UsuarioDTO;
import org.example.oauthgithub.mapper.UsuarioMapper;
import org.example.oauthgithub.model.Usuario;
import org.example.oauthgithub.repository.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public UsuarioService(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    // Obtener perfil del usuario autenticado
    public UsuarioDTO obtenerPerfilUsuario(Authentication authentication) {
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String githubId = String.valueOf(oAuth2User.getAttributes().get("id"));

        Usuario usuario = usuarioRepository.findByGithubId(githubId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return usuarioMapper.toDTO(usuario);
    }

    public List<UsuarioDTO> listarTodosLosUsuarios() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        List<UsuarioDTO> usuariosDTO = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            usuariosDTO.add(usuarioMapper.toDTO(usuario));
        }

        return usuariosDTO;
    }

    public Usuario obtenerUsuarioPorGithubId(String githubId) {
        return usuarioRepository.findByGithubId(githubId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }
}