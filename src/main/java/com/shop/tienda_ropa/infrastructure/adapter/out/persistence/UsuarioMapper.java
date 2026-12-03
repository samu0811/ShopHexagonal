package com.shop.tienda_ropa.infrastructure.adapter.out.persistence;

import org.springframework.stereotype.Component;

import com.shop.tienda_ropa.domain.model.Rol;
import com.shop.tienda_ropa.domain.model.Usuario;

@Component
public class UsuarioMapper {

    public Usuario toDomain(UsuarioJpaEntity entity) {
        if (entity == null) {
            return null;
        }
        Rol rol = entity.getRol() != null ? entity.getRol() : Rol.USER;
        return new Usuario(entity.getId(), entity.getNombre(), entity.getDocumento(),entity.getEmail(), entity.getCelular(), entity.getPassword(),rol);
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
        entity.setRol(usuarios.getRol() != null ? usuarios.getRol() : Rol.USER);
        return entity;
    }
}
