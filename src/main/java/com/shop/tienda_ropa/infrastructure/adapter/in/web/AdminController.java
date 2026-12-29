package com.shop.tienda_ropa.infrastructure.adapter.in.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.shop.tienda_ropa.domain.model.EstadoPedido;
import com.shop.tienda_ropa.domain.port.in.PedidoUseCase;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;




@Controller
@RequestMapping("/admin")
public class AdminController {

    private final PedidoUseCase pedidoUseCase;

    public AdminController(PedidoUseCase pedidoUseCase){
        this.pedidoUseCase=pedidoUseCase;
    }
    
    @GetMapping
    public String panel(){
        return "admin/panel";
    }

    @PostMapping("/pedidos/{id}/estado")
    public String CambiarEstado(@PathVariable Long id, @PathVariable EstadoPedido estado, RedirectAttributes redirect) {
        pedidoUseCase.cambiarEstado(id, estado);
        redirect.addFlashAttribute("mensaje","Estado del pedido #"+ id + " actualizado a " + estado + ".");
        return "redirect:/admin/pedidos";
    }

    @GetMapping("/pedidos")
    public String listarPedidos(Model model) {
        model.addAttribute("pedidos",pedidoUseCase.listarTodos());
        model.addAttribute("estados", EstadoPedido.values());
        return "admin/pedidos";
       
    }
    
    
}
