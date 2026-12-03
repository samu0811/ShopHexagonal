package com.shop.tienda_ropa.domain.model;

import java.util.regex.Pattern;

import com.shop.tienda_ropa.domain.exception.ReglaNegocioException;

public class Usuario {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private Long id;
    private String nombre;
    private String documento;
    private String email;
    private String celular;
    private String password;
    private Rol rol;

    public Usuario(){

    }

    public Usuario(Long id, String nombre,String documento,String email, String celular, String password){
        this(id,nombre,documento,email,celular,password,Rol.USER);
    }

    public Usuario(Long id, String nombre,String documento,String email, String celular, String password,Rol rol){
        this.id=id;
        this.nombre=nombre;
        this.documento=documento;
        this.email=email;
        this.celular=celular;
        this.password=password;
        this.rol=rol != null? rol:Rol.USER;
    }

    public void normalizarYValidar(){
        this.nombre = limpiarTexto(this.nombre);
        this.documento = limpiarTexto(this.documento);
        this.email = limpiarTexto(this.email);
        this.celular = limpiarTexto(this.celular);
        this.password = limpiarTexto(this.password);
        if(this.email != null){
            this.email = this.email.toLowerCase();
        }
        if(this.rol == null){
            this.rol = Rol.USER;
        }
        if(this.nombre == null || this.nombre.length() >80){
            throw new ReglaNegocioException("nombre","El nombre es obligatorio y no debe superar los 80 caracteres");
        }
        if(this.documento == null || this.documento.length() >10){
            throw new ReglaNegocioException("documento","El documento es obligatorio y no debe superar los 20 caracteres");
        }
        if(this.celular == null || this.celular.length() >10){
            throw new ReglaNegocioException("celular","El celular es obligatorio y no debe superar los 15 caracteres");
        }
        if(this.email != null && (this.email.length() >250 || !EMAIL_PATTERN.matcher(this.email).matches())){
            throw new ReglaNegocioException("email","El email no tiene un formato válido");
        }
        if(this.id == null && (this.password == null ||  this.password.trim().length() < 10)){
            throw new ReglaNegocioException("password","El password es obligatorio y no debe tener menos de 10 caracteres");
        }
        if(this.id != null && this.password != null && !this.password.isBlank() && this.password.trim().length() < 10){
            throw new ReglaNegocioException("password","El password no debe tener menos de 10 caracteres");
        }
    }

    private String limpiarTexto(String texto){
        if(texto == null){
            return null;
        }
        String limpio = texto.trim();
        return limpio.isEmpty() ? null : limpio;
    }

 

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }

    public String getDocumento(){
        return documento;
    }
    public void setDocumento(String documento){
        this.documento=documento;
    }

    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }

    public String getCelular(){
        return celular;
    }
    public void setCelular(String celular){
        this.celular=celular;
    }

    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public Rol getRol(){
        return rol;
    }

    public void setRol(Rol rol){
        this.rol=rol;
    }

}
