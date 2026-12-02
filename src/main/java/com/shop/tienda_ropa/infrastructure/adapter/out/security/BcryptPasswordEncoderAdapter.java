package com.shop.tienda_ropa.infrastructure.adapter.out.security;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.shop.tienda_ropa.domain.port.out.EncriptadorPasswordPort;

@Component 
public class BcryptPasswordEncoderAdapter implements EncriptadorPasswordPort{

    private final PasswordEncoder passwordEncoder;

    public BcryptPasswordEncoderAdapter(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String encriptar(String password) {
        return passwordEncoder.encode(password);
    }
}
