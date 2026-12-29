package com.shop.tienda_ropa.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.shop.tienda_ropa.domain.exception.ReglaNegocioException;

public class Pedido {

    private Long id;
    private Usuario usuario;
    private LocalDateTime fechaCreacion;
    private String direccionEnvio;
    private String ciudad;
    private String metodoPago;
    private EstadoPedido estado;
    private BigDecimal total;
    private List<DetallePedido> detalles = new ArrayList<>();


    public Pedido(Long id, Usuario usuario, LocalDateTime fechaCreacion, String direccionEnvio, String ciudad,
            String metodoPago, EstadoPedido estado, BigDecimal total, List<DetallePedido> detalles) {
        this.id = id;
        this.usuario = usuario;
        this.fechaCreacion = fechaCreacion;
        this.direccionEnvio = direccionEnvio;
        this.ciudad = ciudad;
        this.metodoPago = metodoPago;
        this.estado = estado;
        this.total = total;
        this.detalles = detalles;
    }

    public Pedido(){}

    public void validarYCalculartotal(){
        if(this.usuario == null){
            throw new ReglaNegocioException("usuario","Debe iniciar sesion para confirmar el pedido");
        }
        if(this.direccionEnvio==null || this.direccionEnvio.trim().isEmpty()){
            throw new ReglaNegocioException("direccionEnvio","La direccion de envio es obligatoria");
            
        }
        if(this.ciudad==null || this.ciudad.trim().isEmpty()){
            throw new ReglaNegocioException("ciudad","La ciudad de envio es obligatoria");
        }
        if(this.metodoPago == null || this.metodoPago.trim().isEmpty()){
            throw new ReglaNegocioException("metodoPago","El metodo de pago es obligatorio");
        }
        if (this.detalles == null || this.detalles.isEmpty()) {
            throw new ReglaNegocioException("detalle","El carrito es vacio");
        }
        this.direccionEnvio=direccionEnvio.trim();
        this.ciudad=ciudad.trim();
        this.metodoPago=metodoPago.trim();
        if(this.fechaCreacion == null){
            this.fechaCreacion = LocalDateTime.now();
        }
        if(this.estado==null){
            this.estado=EstadoPedido.PAGADO;
        }
        this.total=this.detalles.stream().map(DetallePedido::getSubtotal).reduce(BigDecimal.ZERO,BigDecimal::add);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(String direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }

}
