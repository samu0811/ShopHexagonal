package com.shop.tienda_ropa.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.shop.tienda_ropa.domain.model.Usuario;

public interface UsuarioRepositoryPort {

    List<Usuario> buscarTodos();
    Optional<Usuario> buscarPorId(Long id);
    Usuario guardar(Usuario usuarios);
    void eliminarPorId(Long id);

    boolean existePorDocumento(String documento);
    boolean existePorDocumentoExcluyendoId(String documento, Long id);
}
