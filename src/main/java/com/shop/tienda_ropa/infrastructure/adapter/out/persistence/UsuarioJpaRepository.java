package com.shop.tienda_ropa.infrastructure.adapter.out.persistence;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioJpaEntity,Long>{
    Optional<UsuarioJpaEntity> findByEmail(String email);
    boolean existsByDocumento(String documento);
    boolean existsByDocumentoAndIdNot(String documento,Long id);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email,Long id);
}
