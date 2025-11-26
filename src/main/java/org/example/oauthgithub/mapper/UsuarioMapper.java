package org.example.oauthgithub.mapper;

import org.example.oauthgithub.dto.UsuarioDTO;
import org.example.oauthgithub.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public UsuarioDTO toDTO(Usuario usuario) {
        if (usuario == null) {
            return null;
        }

        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(usuario.getId());
        dto.setGithubId(usuario.getGithubId());
        dto.setUsername(usuario.getUsername());
        dto.setEmail(usuario.getEmail());
        dto.setAvatarUrl(usuario.getAvatarUrl());
        dto.setFechaRegistro(usuario.getFechaRegistro());

        return dto;
    }

    public Usuario toEntity(UsuarioDTO dto) {
        if (dto == null) {
            return null;
        }

        Usuario usuario = new Usuario();
        usuario.setId(dto.getId());
        usuario.setGithubId(dto.getGithubId());
        usuario.setUsername(dto.getUsername());
        usuario.setEmail(dto.getEmail());
        usuario.setAvatarUrl(dto.getAvatarUrl());
        usuario.setFechaRegistro(dto.getFechaRegistro());

        return usuario;
    }
}