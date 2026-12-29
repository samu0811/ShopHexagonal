package com.shop.tienda_ropa.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.shop.tienda_ropa.domain.model.Pedido;

public interface PedidoRepositoryPort {

    Pedido guardar(Pedido pedido);
    Optional<Pedido> buscarPorId(Long id);
    List<Pedido> buscarPorUsuarioId(Long usuarioId);
    List<Pedido> buscarTodos();
}
