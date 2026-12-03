package com.shop.tienda_ropa.infrastructure.adapter.out.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductoJpaRepository extends JpaRepository<ProductoJpaEntity,Long>{

    boolean existsByCodigo(String codigo);

    boolean existsByCodigoAndIdNot(String codigo,Long id);

    List<ProductoJpaEntity> findByCategoriaId(Long id);

    @Query("SELECT p FROM ProductoJpaEntity p WHERE " + " LOWER(p.nombre) LIKE LOWER(CONCAT('%', :termino, '%')) OR " + 
    " LOWER(p.marca) LIKE LOWER(CONCAT('%', :termino, '%')) OR " + "LOWER(p.codigo) LIKE LOWER(CONCAT('%', :termino, '%'))")

    List<ProductoJpaEntity> buscarPorTermino(@Param("termino") String termino);

    boolean existsByCategoriaId(Long categoriaId);
    


}
