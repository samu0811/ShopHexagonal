package com.shop.tienda_ropa.domain.port.in;

import java.util.List;

import com.shop.tienda_ropa.domain.model.Usuario;

public interface UsuarioUseCase {

    List<Usuario> listar();
    Usuario buscarPorId(Long id);
    Usuario guardar(Usuario usuarios);
    void eliminar(Long id);
    
}
