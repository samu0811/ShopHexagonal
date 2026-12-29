package com.shop.tienda_ropa.domain.model;

import java.math.BigDecimal;

import com.shop.tienda_ropa.domain.exception.ReglaNegocioException;

public class Producto {

    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private String marca;
    private String color;
    private String talla;
    private BigDecimal precio;
    private Integer cantidadDisponible;
    private String imagenUrl;
    
    private Categoria categoria;

    public Producto(){

    }

    public boolean stockDisponible(){
        return cantidadDisponible != null && cantidadDisponible > 0;
    }

    public boolean stockSuficiente(Integer cantidad){
        return cantidad > 0 && cantidadDisponible != null && cantidadDisponible >= cantidad;
    }

    public void descontarStock(Integer cantidad){
        if(cantidad <= 0){
            throw new ReglaNegocioException("CantidadDisponible","La cantidad a descontar debe ser mayor a cero");
        }
        if(!stockSuficiente(cantidad)){
            throw new  ReglaNegocioException("cantidadDisponible","Stock insuficiente para  el producto" + this.nombre);
        }
        this.cantidadDisponible -= cantidad;
    }

    public void devolverStock(Integer cantidad){
        if(cantidad>0){
            this.cantidadDisponible += cantidad;
        }
    }

    public void ReponerStock(Integer cantidad){
        if(cantidad <= 0){
            throw new ReglaNegocioException("CantidadDisponible","La cantidad a reponer debe ser mayor a cero");
        }
        Integer stockActual = this.cantidadDisponible != null ? this.cantidadDisponible : 0;
        this.cantidadDisponible = stockActual + cantidad;
    }

    public void normalizarYValidar(){
        this.codigo = limpiarTexto(this.codigo);
        if(this.codigo != null){
            this.codigo = this.codigo.toUpperCase();
        }
        this.nombre = limpiarTexto(this.nombre);
        this.descripcion = limpiarTexto(this.descripcion);
        this.marca = limpiarTexto(this.marca);
        this.color = limpiarTexto(this.color);
        this.talla = limpiarTexto(this.talla);
        if(talla != null){
            this.talla = this.talla.toUpperCase();
        }
        this.imagenUrl = limpiarTexto(this.imagenUrl);
        if(this.codigo == null || this.codigo.length()>30){
            throw new ReglaNegocioException("codigo","El codigo del producto es obligatorio y no puede superar los 30 caracteres");
        }
        if(this.nombre == null || this.nombre.length()>100){
            throw new ReglaNegocioException("nombre","El nombre del producto es obligatorio y no puede superar los 100 caracteres");
        }
        if(this.marca == null || this.marca.length()>150){
            throw new ReglaNegocioException("marca","La marca del producto es obligatoria y no puede superar los 150 caracteres");
        }
        if(this.color == null || this.color.length()>20){
            throw new ReglaNegocioException("color","El color del producto es obligatorio y no puede superar los 20 caracteres");
        }
        if(this.talla == null || this.talla.length()>10){
            throw new ReglaNegocioException("talla","La talla del producto es obligatoria y no puede superar los 10 caracteres");
        }
        if(this.descripcion == null || this.descripcion.length()>500){
            throw new ReglaNegocioException("descripcion","La descripcion del producto es obligatoria y no puede superar los 500 caracteres");
        }
        if(this.precio == null || this.precio.compareTo(BigDecimal.ZERO) <= 0){
            throw new ReglaNegocioException("precio","El precio del producto debe ser mayor a cero");
        }
        if(this.cantidadDisponible == null || this.cantidadDisponible < 0){
            throw new ReglaNegocioException("cantidadDisponible","La cantidad disponible del producto debe ser mayor a 0");
        }
        if(this.categoria == null || this.categoria.getId() == null ){
            throw new ReglaNegocioException("categoria","La categoria del producto es obligatoria");
        }
    }

    private String limpiarTexto(String texto){
        if(texto == null){
            return null;
        }
        String limpio = texto.trim();
        return limpio.isEmpty() ? null : limpio;

    }

    public Boolean tieneStock(){
        return cantidadDisponible != null && cantidadDisponible>0;
    }

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }

    public String getCodigo(){
        return codigo;
    }
    public void setCodigo(String codigo){
        this.codigo=codigo;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre= nombre;
    }

    public String getDescripcion(){
        return descripcion;
    }
    public void setDescripcion(String descripcion){
        this.descripcion=descripcion;
    }

    public String getMarca(){
        return marca;
    }
    public void setMarca(String marca){
        this.marca=marca;
    }

    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color=color;
    }

    public String getTalla(){
        return talla;
    }
    public void setTalla(String talla){
        this.talla=talla;
    }

    public BigDecimal getPrecio(){
        return precio;
    }
    public void setPrecio(BigDecimal precio){
        this.precio=precio;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }
    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public Integer getCantidadDisponible(){
        return cantidadDisponible;
    }
    public void setCantidadDisponible(Integer cantidadDisponible){
        this.cantidadDisponible=cantidadDisponible;
    }

    public Categoria getCategoria(){
        return categoria;
    }
    public void  setCategoria(Categoria categoria){
        this.categoria=categoria;
    }


    



    


}
