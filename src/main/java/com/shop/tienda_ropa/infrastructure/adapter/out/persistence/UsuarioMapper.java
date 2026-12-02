package com.shop.tienda_ropa.infrastructure.adapter.out.persistence;

import org.springframework.stereotype.Component;

import com.shop.tienda_ropa.domain.model.Usuario;

@Component
public class UsuarioMapper {

    public Usuario toDomain(UsuarioJpaEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Usuario(entity.getId(), entity.getNombre(), entity.getDocumento(),entity.getEmail(), entity.getCelular(), entity.getPassword());
    }

    public UsuarioJpaEntity toEntity(Usuario usuarios){
        if (usuarios==null) {
            return null;
        }
        UsuarioJpaEntity entity=new UsuarioJpaEntity();
        entity.setId(usuarios.getId());
        entity.setNombre(usuarios.getNombre());
        entity.setDocumento(usuarios.getDocumento());
        entity.setEmail(usuarios.getEmail());
        entity.setCelular(usuarios.getCelular());
        entity.setPassword(usuarios.getPassword());
        return entity;
    }
}
