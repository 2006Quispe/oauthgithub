package org.example.oauthgithub.security;

import org.example.oauthgithub.model.Usuario;
import org.example.oauthgithub.repository.UsuarioRepository;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UsuarioRepository usuarioRepository;

    public CustomOAuth2UserService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        Map<String, Object> attributes = oAuth2User.getAttributes();
        String githubId = String.valueOf(attributes.get("id"));
        String username = (String) attributes.get("login");
        String email = (String) attributes.get("email");
        String avatarUrl = (String) attributes.get("avatar_url");
        String accessToken = userRequest.getAccessToken().getTokenValue();

        Usuario usuario = usuarioRepository.findByGithubId(githubId)
                .orElse(new Usuario());

        usuario.setGithubId(githubId);
        usuario.setUsername(username);
        usuario.setEmail(email);
        usuario.setAvatarUrl(avatarUrl);
        usuario.setAccessToken(accessToken);

        if (usuario.getId() == null) {
            usuario.setFechaRegistro(LocalDateTime.now());
        }

        usuarioRepository.save(usuario);

        return oAuth2User;
    }
}