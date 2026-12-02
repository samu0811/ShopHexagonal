package com.shop.tienda_ropa.domain.model;

public class Categoria {
    
    private Long id;
    private String nombre ;
    private String descripcion;

    public Categoria() {
        
    }

    public Categoria(Long id, String nombre,String descripcion){
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public static Categoria conId(Long id){
        Categoria categoria = new Categoria();
        categoria.setId(id);
        return categoria;
    }

    private String limpiarTexto(String texto){
        if(texto == null){
            return null;
        }
        String limpio = texto.trim();
        return limpio.isEmpty() ? null : limpio;
    }

    public void normalizarYValidar(){
        this.nombre=limpiarTexto(this.nombre);
        this.descripcion=limpiarTexto(this.descripcion);

        if(this.nombre == null){
            throw new IllegalArgumentException("El nombre de la categoria no puede ser nulo o vacio");
        }
        if(this.nombre.length() > 80){
            throw new IllegalArgumentException("El nombre de la categoria no puede tener mas de 80 caracteres");
        }
        if(this.descripcion != null && this.descripcion.length() > 250){
            throw new IllegalArgumentException("La descripcion de la categoria no puede tener mas de 250 caracteres");
        }
    }

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getDescripcion(){
        return descripcion;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

}
