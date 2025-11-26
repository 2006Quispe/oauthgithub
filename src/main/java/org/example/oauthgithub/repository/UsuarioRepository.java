package org.example.oauthgithub.repository;

import org.example.oauthgithub.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByGithubId(String githubId);
    Optional<Usuario> findByUsername(String username);
}

