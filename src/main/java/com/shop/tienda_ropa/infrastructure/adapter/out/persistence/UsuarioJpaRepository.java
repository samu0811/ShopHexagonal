package com.shop.tienda_ropa.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioJpaEntity,Long>{
    boolean existsByDocumento(String documento);
    boolean existsByDocumentoAndIdNot(String documento,Long id);
}
