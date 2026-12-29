package com.shop.tienda_ropa.domain.port.in;

import java.util.Collection;
import java.util.List;

import com.shop.tienda_ropa.domain.model.EstadoPedido;
import com.shop.tienda_ropa.domain.model.ItemCarrito;
import com.shop.tienda_ropa.domain.model.Pedido;

public interface PedidoUseCase {

    Pedido crearPedido(String emailUsuario,String direccionEnvio, String ciudad, String medotoPago, Collection<ItemCarrito> itemsCarrito);
    List<Pedido> listarPorUsuario(String emailUsuario);
    List<Pedido> listarTodos();
    Pedido buscarPorId(Long id);
    Pedido cambiarEstado(Long pedidoId, EstadoPedido nuevoEstado);

}
