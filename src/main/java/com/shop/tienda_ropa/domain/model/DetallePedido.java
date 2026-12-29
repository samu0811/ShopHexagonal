package com.shop.tienda_ropa.domain.model;

import java.math.BigDecimal;

public class DetallePedido {

    private Long id;
    private Producto producto;
    private Integer cantidad;
    private BigDecimal precioUnitario;

    public DetallePedido(){

    }
    
    public DetallePedido(Long id, Producto producto,Integer cantidad, BigDecimal precioUnitario){
        this.id=id;
        this.producto=producto;
        this.cantidad=cantidad;
        this.precioUnitario=precioUnitario;
    }

    public BigDecimal getSubtotal(){
        if(precioUnitario == null){
            return BigDecimal.ZERO;
        }
        return precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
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
    public BigDecimal getPrecioUnitario(){
        return precioUnitario;
    }
    public void setPrecioUnitario(BigDecimal precioUnitario){
        this.precioUnitario=precioUnitario;
    }


}
