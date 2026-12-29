package com.shop.tienda_ropa.application.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shop.tienda_ropa.domain.exception.ReglaNegocioException;
import com.shop.tienda_ropa.domain.model.DetallePedido;
import com.shop.tienda_ropa.domain.model.EstadoPedido;
import com.shop.tienda_ropa.domain.model.ItemCarrito;
import com.shop.tienda_ropa.domain.model.Pedido;
import com.shop.tienda_ropa.domain.model.Producto;
import com.shop.tienda_ropa.domain.model.Usuario;
import com.shop.tienda_ropa.domain.port.in.PedidoUseCase;
import com.shop.tienda_ropa.domain.port.out.PedidoRepositoryPort;
import com.shop.tienda_ropa.domain.port.out.ProductoRepositoryPort;
import com.shop.tienda_ropa.domain.port.out.UsuarioRepositoryPort;

@Service
public class PedidoService implements PedidoUseCase {

    private final PedidoRepositoryPort pedidoRepository;
    private final ProductoRepositoryPort productRepository;
    private final UsuarioRepositoryPort usuarioRepository;

    public PedidoService(PedidoRepositoryPort pedidoRepotory, ProductoRepositoryPort productoReposity,
            UsuarioRepositoryPort usuarioRepository) {
        this.pedidoRepository = pedidoRepotory;
        this.productRepository = productoReposity;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional
    public Pedido crearPedido(String emailUsuario, String dirreccionEnvio, String ciudad, String metodoPago,
            Collection<ItemCarrito> itemsCarrito) {
        if (itemsCarrito == null || itemsCarrito.isEmpty()) {
            throw new ReglaNegocioException("carrito", "No hay productos en el carrito");
        }
        Usuario usuario = usuarioRepository.buscarPorEmail(emailUsuario)
                .orElseThrow(() -> new ReglaNegocioException("usuario", "usuario no encontrado"));

        List<DetallePedido> detalles = new ArrayList<>();

        for(ItemCarrito item:itemsCarrito){
            Producto productoActual = productRepository.buscarPorId(item.getProducto().getId())
                .orElseThrow(()-> new ReglaNegocioException("producto","el producto no existe"+ item.getProducto().getNombre()));

                productoActual.descontarStock(item.getCantidad());
                productRepository.guardar(productoActual);

                DetallePedido detalle = new DetallePedido(
                    null,
                    productoActual,
                    item.getCantidad(),
                    productoActual.getPrecio()
                );
                detalles.add(detalle);
        }

        Pedido pedido = new Pedido(
            null,
            usuario,
            LocalDateTime.now(),
            dirreccionEnvio,
            ciudad,
            metodoPago,
            EstadoPedido.PAGADO,
            null,
            detalles
        );
        pedido.validarYCalculartotal();

        return pedidoRepository.guardar(pedido);

    }

    @Override 
    @Transactional(readOnly = true)
    public List<Pedido> listarPorUsuario(String emailUsuario){
        Usuario usuario = usuarioRepository.buscarPorEmail(emailUsuario)    
            .orElseThrow(()-> new ReglaNegocioException("usuario","Usuario no encontrado"));
            return pedidoRepository.buscarPorUsuarioId(usuario.getId());
    }

    @Override
    @Transactional (readOnly = true)
    public List<Pedido> listarTodos(){
        return pedidoRepository.buscarTodos();
    }

    @Override
    @Transactional(readOnly = true)
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("pedido", "Pedido no encontrado"));
    }

    @Override 
    @Transactional(readOnly = true)
    public Pedido cambiarEstado(Long pedidoId, EstadoPedido nuevoEstado){
        Pedido pedido = buscarPorId(pedidoId);
        if(nuevoEstado == EstadoPedido.CANCELADO && pedido.getEstado() != EstadoPedido.CANCELADO){
            for(DetallePedido detalle : pedido.getDetalles()){
                Producto producto = productRepository.buscarPorId(detalle.getProducto().getId()).orElse(null);
                if(producto != null){
                    producto.devolverStock(detalle.getCantidad());
                    productRepository.guardar(producto);
                }
            }
        }
        pedido.setEstado(nuevoEstado);
        return pedidoRepository.guardar(pedido);
    }

}
