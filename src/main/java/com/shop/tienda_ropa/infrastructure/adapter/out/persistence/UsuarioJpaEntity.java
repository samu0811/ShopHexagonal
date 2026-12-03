package com.shop.tienda_ropa.infrastructure.adapter.out.persistence;

import com.shop.tienda_ropa.domain.model.Rol;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "usuarios")
public class UsuarioJpaEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 80)
    private String nombre;

    @Column(nullable = false,unique = true, length = 10)
    private String documento;

    @Column(length = 10)
    private String celular;

    @Column(length = 250)
    private String email;

    @Column (nullable = false, length = 100)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Rol rol;

    public UsuarioJpaEntity(){

    }

    public Rol getRol(){
        return rol;
    }
    public void setRol(Rol rol){
        this.rol=rol;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }
    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getCelular() {
        return celular;
    }
    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    
    
}
