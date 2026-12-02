package com.shop.tienda_ropa.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.shop.tienda_ropa.domain.model.Usuario;
import com.shop.tienda_ropa.domain.port.out.UsuarioRepositoryPort;

@Repository 
public class UsuarioPersistenceAdapter implements UsuarioRepositoryPort{

    private final UsuarioJpaRepository jpaRepository;
    private final UsuarioMapper mapper;

    public UsuarioPersistenceAdapter(UsuarioJpaRepository jpaRepository, UsuarioMapper mapper){
        this.jpaRepository=jpaRepository;
        this.mapper=mapper;
    }

    @Override 
    public List<Usuario> buscarTodos(){
        return jpaRepository.findAll(Sort.by("nombre")).stream().map(mapper::toDomain).toList();
    }

    @Override 
    public Optional<Usuario> buscarPorId(Long id){
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email){
        return jpaRepository.findByEmail(email).map(mapper::toDomain);
    }

    @Override 
    public Usuario guardar(Usuario usuarios){
        UsuarioJpaEntity guardar = jpaRepository.save(mapper.toEntity(usuarios));
        return mapper.toDomain(guardar);
    }

    @Override 
    public void eliminarPorId(Long id){
        jpaRepository.deleteById(id);
    }

    @Override 
    public boolean existePorDocumento(String documento){
        return jpaRepository.existsByDocumento(documento);
    }

    @Override 
    public boolean existePorDocumentoExcluyendoId(String documento,Long id){
        return jpaRepository.existsByDocumentoAndIdNot(documento, id);
    }

    @Override
    public boolean existePorEmail(String email){
        return jpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existePorEmailExcluyendoId(String email,Long id){
        return jpaRepository.existsByEmailAndIdNot(email, id);
    }
}
