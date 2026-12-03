package com.shop.tienda_ropa.infrastructure.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.shop.tienda_ropa.domain.model.Rol;
import com.shop.tienda_ropa.domain.model.Usuario;
import com.shop.tienda_ropa.domain.port.out.EncriptadorPasswordPort;
import com.shop.tienda_ropa.domain.port.out.UsuarioRepositoryPort;

@Component 
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepositoryPort usuarioRepository;
    private final EncriptadorPasswordPort encriptadorPassword;

    public DataInitializer(UsuarioRepositoryPort usuarioRepository, EncriptadorPasswordPort encriptadorPassword) {
        this.usuarioRepository = usuarioRepository;
        this.encriptadorPassword = encriptadorPassword;
    }

    @Override
    public void run(String... args) {
        String emailAdmin = "admin@tienda.com";
        if (!usuarioRepository.existePorEmail(emailAdmin)) {
            Usuario admin = new Usuario(null, "administrador principal", "1000000000", emailAdmin, "3000000000",
                    encriptadorPassword.encriptar("admin123"), Rol.ADMIN);

            usuarioRepository.guardar(admin);
        }
    }
}
