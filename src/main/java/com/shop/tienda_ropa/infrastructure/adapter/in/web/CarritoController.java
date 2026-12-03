package com.shop.tienda_ropa.infrastructure.adapter.in.web;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.shop.tienda_ropa.domain.model.ItemCarrito;
import com.shop.tienda_ropa.domain.model.Producto;
import com.shop.tienda_ropa.domain.port.in.ProductoUseCase;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PostMapping;



@Controller 
@RequestMapping ("/carrito")
public class CarritoController {

    private final ProductoUseCase productoUseCase;

    public CarritoController(ProductoUseCase productoUseCase) {
        this.productoUseCase = productoUseCase;
    }

    @GetMapping("")
    public String verCarrito(HttpSession session, Model model) {
        Map<Long, ItemCarrito> carrito = obtenerCarrito(session);

        BigDecimal total = carrito.values().stream().map(ItemCarrito::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        model.addAttribute("items", carrito.values());
        model.addAttribute("total", total);
        Integer cantidadTotal = carrito.values().stream().mapToInt(ItemCarrito::getCantidad).sum();
        model.addAttribute("cantidadCarrito", cantidadTotal);
        return "carrito/ver";
    }

    @PostMapping("/agregar")
    public String agregar(@RequestParam Long productoId,
                          @RequestParam(defaultValue = "1") int cantidad,
                          HttpSession session,
                          RedirectAttributes redirect) {
        if(cantidad <= 0){
            redirect.addFlashAttribute("error","La cantidad tiene que ser mayor a 0");
            return "redirect:/";
        }
        Producto producto = productoUseCase.buscarPorId(productoId);
        Map<Long, ItemCarrito> carrito = obtenerCarrito(session);

        Integer cantidadActual = carrito.containsKey(productoId)? carrito.get(productoId).getCantidad() : 0;
        Integer totalSolicitado = cantidadActual + cantidad;

        if(!producto.stockSuficiente(totalSolicitado)){
            redirect.addFlashAttribute("error","No hay suficiente stock para el producto: " + producto.getNombre() + ". Stock disponible: " + producto.getCantidadDisponible());
            return "redirect:/";
        }

        if(carrito.containsKey(productoId)){
            carrito.get(productoId).sumarCantidad(cantidad);
        }else{
            carrito.put(productoId, new ItemCarrito(producto, cantidad));
        }

        session.setAttribute("carrito", carrito);
        redirect.addFlashAttribute("mensaje"," Se agrego " + producto.getNombre() + " al carrito");
        return "redirect:/";
    }

    @PostMapping("/eliminar/{productoId}")
    public String eliminar(@PathVariable Long productoId, HttpSession session, RedirectAttributes redirect) {
        Map<Long, ItemCarrito> carrito = obtenerCarrito(session);
        carrito.remove(productoId);
        session.setAttribute("carrito", carrito);
        redirect.addFlashAttribute("mensaje","Producto eliminado del carrito");
        return "redirect:/carrito";
    }

    @SuppressWarnings("unchecked")
    private Map<Long, ItemCarrito> obtenerCarrito(HttpSession session) {
        Map<Long, ItemCarrito> carrito = (Map<Long, ItemCarrito>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = new LinkedHashMap<>();
            session.setAttribute("carrito", carrito);
        }
        return carrito;
    }
    
    

}
