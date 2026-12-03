package com.shop.tienda_ropa.domain.model;

import java.math.BigDecimal;

public class ItemCarrito {

    private Producto producto;
    private Integer cantidad;

    public ItemCarrito(Producto producto, Integer cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public BigDecimal getSubtotal(){
        if(producto==null || producto.getPrecio()==null){
            return BigDecimal.ZERO;
        }
        return producto.getPrecio().multiply(BigDecimal.valueOf(cantidad));
    }

    public void sumarCantidad(Integer extra){
        this.cantidad += extra;
    }

    public Producto getProducto(){
        return producto;
    }

    public void setProducto(Producto producto){
        this.producto=producto;
    }

    public Integer getCantidad(){
        return cantidad;
    }

    public void setCantidad(Integer cantidad){
        this.cantidad=cantidad;
    }

   
}
