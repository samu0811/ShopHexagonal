package com.shop.tienda_ropa.infrastructure.adapter.in.web;

import com.shop.tienda_ropa.domain.model.Usuario;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UsuarioForm {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max=80,message="el nombre no puede exceder 80 caracteres")
    private String nombre;

    @NotBlank(message = "El documento es obligatorio")
    @Size(max = 10, message = "El documento es obligatorio")
    @Column(nullable = false,unique = true)
    private String documento;

    @NotBlank( message = "El correo electronico es obligatorio")
    @Size(max = 250, message = "El correo electronico no puede superar 250 caracteres")
    @Email (message = "El correo electronico no es valido")
    private String email;

    @NotBlank(message = "el celular es obligatorio")
    @Size(max = 10, message = "el celular no puede superar 10 digitos")
    private String celular;

    @NotBlank (message = "la contraseña es obligatoria")
    @Size(max = 100, message = "la contraseña no puede superar 100 caracteres")
    private String password;

    public static UsuarioForm desde(Usuario usuarios){
        UsuarioForm form = new UsuarioForm();
        form.setId(usuarios.getId());
        form.setNombre(usuarios.getNombre());
        form.setDocumento(usuarios.getDocumento());
        form.setEmail(usuarios.getEmail());
        form.setCelular(usuarios.getCelular());
        form.setPassword(usuarios.getPassword());
        return form;
    }

    public Usuario aDominio(){
        return new Usuario(id,nombre,documento,email,celular, password);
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

}
