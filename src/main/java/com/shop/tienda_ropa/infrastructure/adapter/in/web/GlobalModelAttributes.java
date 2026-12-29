package com.shop.tienda_ropa.infrastructure.adapter.in.web;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.shop.tienda_ropa.domain.model.ItemCarrito;

import jakarta.servlet.http.HttpSession;

@ControllerAdvice
public class GlobalModelAttributes {

    @SuppressWarnings("unchecked")
    @ModelAttribute
    public void cargarDatosGlobalesCarrito(HttpSession session, Model model){
        Map<Long, ItemCarrito> carrito = (Map<Long, ItemCarrito>) session.getAttribute("carrito");
        
        if(carrito == null || carrito.isEmpty()){
            model.addAttribute("carritoItems", Collections.emptyList());
            model.addAttribute("carritoTotal", BigDecimal.ZERO);
            model.addAttribute("cantidadCarrito",0);
        }else {
            Collection<ItemCarrito> items = carrito.values();
            BigDecimal total = items.stream().map(ItemCarrito::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
            Integer cantidad = items.stream().mapToInt(ItemCarrito::getCantidad).sum();

            model.addAttribute("carritoItems", items);
            model.addAttribute("carritoTotal", total);
            model.addAttribute("cantidadCarrito", cantidad);
        }
    }
}
