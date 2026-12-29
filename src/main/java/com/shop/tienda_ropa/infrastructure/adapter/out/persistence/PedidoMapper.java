package com.shop.tienda_ropa.infrastructure.adapter.out.persistence;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.shop.tienda_ropa.domain.model.DetallePedido;
import com.shop.tienda_ropa.domain.model.Pedido;

@Component
public class PedidoMapper {

    private final UsuarioMapper usuarioMappper;
    private final ProductoMapper productoMapper;

    public PedidoMapper(UsuarioMapper usuarioMapper,ProductoMapper productoMapper){
        this.usuarioMappper=usuarioMapper;
        this.productoMapper = productoMapper;
    }

    public Pedido toDomain(PedidoJpaEntity entity){
        if(entity ==null){
            return null;
        }
        List<DetallePedido> detalles = entity.getDetalles().stream().map(d-> new DetallePedido(
            d.getId(),
            productoMapper.toDomain(d.getProducto()),
            d.getCantidad(),
            d.getPrecioUnitario()
        )).toList();

        return new Pedido(
            entity.getId(),
            usuarioMappper.toDomain(entity.getUsuario()),
            entity.getFechaCreacion(),
            entity.getDireccionEnvio(),
            entity.getCiudad(),
            entity.getMetodoPago(),
            entity.getEstado(),
            entity.getTotal(),
            detalles        
        );
    }

    public PedidoJpaEntity toEntity(Pedido pedido){
        if(pedido==null){
            return null;
        }
        PedidoJpaEntity entity = new PedidoJpaEntity();
        entity.setId(pedido.getId());
        entity.setUsuario(usuarioMappper.toEntity(pedido.getUsuario()));
        entity.setFechaCreacion(pedido.getFechaCreacion());
        entity.setDireccionEnvio(pedido.getDireccionEnvio());
        entity.setCiudad(pedido.getCiudad());
        entity.setMetodoPago(pedido.getMetodoPago());
        entity.setEstado(pedido.getEstado());
        entity.setTotal(pedido.getTotal());

        List<DetallePedidoJpaEntity> detallesEntity = new ArrayList<>();
        for(DetallePedido d: pedido.getDetalles()){
            DetallePedidoJpaEntity det = new DetallePedidoJpaEntity();
            det.setId(d.getId());
            det.setPedido(entity);
            det.setProducto(productoMapper.toEntity(d.getProducto()));
            det.setCantidad(d.getCantidad());
            det.setPrecioUnitario(d.getPrecioUnitario());
            detallesEntity.add(det);
        }
        entity.setDetalles(detallesEntity);
        return entity;

    }
}
