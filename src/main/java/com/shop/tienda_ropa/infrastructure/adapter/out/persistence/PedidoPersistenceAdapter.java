package com.shop.tienda_ropa.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.shop.tienda_ropa.domain.model.Pedido;
import com.shop.tienda_ropa.domain.port.out.PedidoRepositoryPort;

@Component 
public class PedidoPersistenceAdapter implements PedidoRepositoryPort{

    private final PedidoJpaRepository jpaRepository;
    private final PedidoMapper mapper;

    public PedidoPersistenceAdapter(PedidoJpaRepository jpaRepository, PedidoMapper mapper){
        this.jpaRepository=jpaRepository;
        this.mapper=mapper;
    }

    @Override 
    public Pedido guardar(Pedido pedido){
        PedidoJpaEntity saved = jpaRepository.save(mapper.toEntity(pedido));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Pedido> buscarPorId(Long id){
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override 
    public List<Pedido> buscarPorUsuarioId(Long usuarioId){
        return jpaRepository.findByUsuarioIdOrderByFechaCreacionDesc(usuarioId).stream().map(mapper::toDomain).toList();
    }

    @Override 
    public List<Pedido> buscarTodos(){
        return jpaRepository.findAllByOrderByFechaCreacionDesc().stream().map(mapper::toDomain).toList();
    }
}
