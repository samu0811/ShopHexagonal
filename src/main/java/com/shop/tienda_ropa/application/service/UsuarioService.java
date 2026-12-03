package com.shop.tienda_ropa.application.service;

import java.util.List;


import com.shop.tienda_ropa.domain.exception.RecursoNoEncontradoException;
import com.shop.tienda_ropa.domain.exception.ReglaNegocioException;
import com.shop.tienda_ropa.domain.model.Rol;
import com.shop.tienda_ropa.domain.model.Usuario;
import com.shop.tienda_ropa.domain.port.in.UsuarioUseCase;
import com.shop.tienda_ropa.domain.port.out.EncriptadorPasswordPort;
import com.shop.tienda_ropa.domain.port.out.UsuarioRepositoryPort;

import jakarta.transaction.Transactional;

@Transactional(Transactional.TxType.SUPPORTS)
public class UsuarioService implements UsuarioUseCase{

    private UsuarioRepositoryPort repositoryPort;
    private EncriptadorPasswordPort encriptadorPassword;

    public UsuarioService(UsuarioRepositoryPort repositoryPort, EncriptadorPasswordPort encriptadorPassword){
        this.repositoryPort=repositoryPort;
        this.encriptadorPassword=encriptadorPassword;
    }

    @Override 
    public List<Usuario> listar(){
        return repositoryPort.buscarTodos();
    }

    @Override 
    public Usuario buscarPorId(Long id){
        return repositoryPort.buscarPorId(id).
        orElseThrow(() -> new RecursoNoEncontradoException("no se encontro ningun usuario"));
    }

    @Override 
    @Transactional 
    public  Usuario guardar(Usuario usuarios){
        boolean duplicada = usuarios.getId() == null
        ?repositoryPort.existePorDocumento(usuarios.getDocumento())
        :repositoryPort.existePorDocumentoExcluyendoId(usuarios.getDocumento(), usuarios.getId());

        if(duplicada){
            throw new ReglaNegocioException("documento","Ya existe un usuario con este documento");
        }
        boolean duplicadaEmail = usuarios.getId() == null
            ?repositoryPort.existePorEmail(usuarios.getEmail())
            :repositoryPort.existePorEmailExcluyendoId(usuarios.getEmail(), usuarios.getId());
        
        if(duplicadaEmail){
            throw new ReglaNegocioException("email","Ya existe un usuario con este email");
        }
        
        if(usuarios.getId() == null){
            usuarios.setPassword(encriptadorPassword.encriptar(usuarios.getPassword()));
            if(usuarios.getRol() == null){
                usuarios.setRol(Rol.USER);
            }
        }else{
            Usuario existente = buscarPorId(usuarios.getId());
            usuarios.setRol(existente.getRol());
            if(usuarios.getPassword() == null || usuarios.getPassword().isBlank()){
                usuarios.setPassword(existente.getPassword());
            }else{
                usuarios.setPassword(encriptadorPassword.encriptar(usuarios.getPassword()));
            }
        }
        return repositoryPort.guardar(usuarios);
    }

    @Override 
    @Transactional
    public void eliminar(Long id){
        buscarPorId(id);
        repositoryPort.eliminarPorId(id);
    }

}
