package com.shop.tienda_ropa.infrastructure.adapter.in.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.shop.tienda_ropa.domain.model.Rol;
import com.shop.tienda_ropa.domain.model.Usuario;
import com.shop.tienda_ropa.domain.port.out.UsuarioRepositoryPort;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepositoryPort usuarioRepository;

    public CustomUserDetailsService(UsuarioRepositoryPort usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.buscarPorEmail(email.trim().toLowerCase())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con el correo: " + email));

        Rol rol = usuario.getRol() != null ? usuario.getRol() : Rol.USER;

        return User.builder()
                .username(usuario.getEmail())
                .password(usuario.getPassword())
                .roles(rol.name())
                .build();
    }
}