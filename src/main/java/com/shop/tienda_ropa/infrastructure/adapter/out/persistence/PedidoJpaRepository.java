package com.shop.tienda_ropa.infrastructure.adapter.out.persistence;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoJpaRepository extends JpaRepository<PedidoJpaEntity, Long> {

    List<PedidoJpaEntity> findByUsuarioIdOrderByFechaCreacionDesc(Long usuarioId);

    List<PedidoJpaEntity> findAllByOrderByFechaCreacionDesc();
}