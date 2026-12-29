package com.shop.tienda_ropa.infrastructure.adapter.in.web;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.shop.tienda_ropa.domain.exception.ReglaNegocioException;
import com.shop.tienda_ropa.domain.model.ItemCarrito;
import com.shop.tienda_ropa.domain.model.Pedido;
import com.shop.tienda_ropa.domain.port.in.PedidoUseCase;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoUseCase pedidoUseCase;

    public PedidoController(PedidoUseCase pedidoUseCase) {
        this.pedidoUseCase = pedidoUseCase;
    }

    @GetMapping("/checkout")
    public String mostrarCheckout(HttpSession session, Model model, RedirectAttributes redirect) {
        Map<Long, ItemCarrito> carrito = obtenerCarrito(session);
        if (carrito == null || carrito.isEmpty()) {
            redirect.addFlashAttribute("mensaje", "Agrega productos al carrito antes de finalizar la compra");
            return "redirect:/carrito";
        }

        BigDecimal total = carrito.values().stream().map(ItemCarrito::getSubtotal).reduce(BigDecimal.ZERO,
                BigDecimal::add);
        Integer cantidadTotal = carrito.values().stream().mapToInt(ItemCarrito::getCantidad).sum();

        model.addAttribute("items", carrito.values());
        model.addAttribute("total", total);
        model.addAttribute("cantidadCarrito", cantidadTotal);

        return "pedidos/checkout";
    }

    @PostMapping("/confirmar")
    public String confirmarPedido(@RequestParam String direccionEnvio, @RequestParam String ciudad,
            @RequestParam String metodoPago,
            Authentication authentication, HttpSession session, RedirectAttributes redirect) {

        Map<Long, ItemCarrito> carrito = obtenerCarrito(session);
        if (carrito == null || carrito.isEmpty()) {
            redirect.addAttribute("mensaje", "Tu carrito esta vacio");
            return "redirect:/carrito";
        }

        try {
            Pedido pedidoCreado = pedidoUseCase.crearPedido(authentication.getName(), direccionEnvio, ciudad,
                    metodoPago, carrito.values());
            session.removeAttribute("carrito");
            redirect.addFlashAttribute("mensaje",
                    "Compra Confimada Tu Pedido: " + pedidoCreado.getId() + " Esta en proceso");
            return "redirect:/pedidos"+ pedidoCreado.getId();
        } catch (ReglaNegocioException e) {
            redirect.addFlashAttribute("error", e.getMessage());
            return "redirect:/pedidos/checkout";
        }
    }

    @GetMapping("/mis-compras")
    public String misCompras(Authentication authentication, HttpSession session, Model model) {
        model.addAttribute("pedidos", pedidoUseCase.listarPorUsuario(authentication.getName()));
        model.addAttribute("cantidadCarrito", contarUnidadesCarrito(session));
        return "pedidos/mis-compras";
    }

    @GetMapping("/{id}")
    public String verDetalle(@PathVariable Long id, Authentication authentication, HttpSession session,
            RedirectAttributes redirect, Model model) {
        try {
            Pedido pedido = pedidoUseCase.buscarPorId(id);
            boolean esAdmin = authentication.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
            boolean esDueno = pedido.getUsuario().getEmail().equalsIgnoreCase(authentication.getName());

            if (!esAdmin && !esDueno) {
                return "error/403";
            }
            model.addAttribute("pedido", pedido);
            model.addAttribute("cantidadCarrito", contarUnidadesCarrito(session));
            return "pedidos/detalle";
        } catch (ReglaNegocioException e) {
            redirect.addFlashAttribute("Error", e.getMessage());
            return "redirect:/pedidos/mis-compras";
        }
    }

    @SuppressWarnings("unchecked")
    private Map<Long, ItemCarrito> obtenerCarrito(HttpSession session) {
        return (Map<Long, ItemCarrito>) session.getAttribute("carrito");
    }

    private Integer contarUnidadesCarrito(HttpSession session){
        Map<Long,ItemCarrito> carrito = obtenerCarrito(session);
        if(carrito==null){
            return 0;
        }
        return carrito.values().stream().mapToInt(ItemCarrito::getCantidad).sum();
    }
}


