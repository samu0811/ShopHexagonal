package com.shop.tienda_ropa.infrastructure.adapter.in.web;

import java.math.BigDecimal;
import java.net.URI;
import java.util.Collections;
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
import org.springframework.web.bind.annotation.RequestHeader;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    private final ProductoUseCase productoUseCase;

    public CarritoController(ProductoUseCase productoUseCase) {
        this.productoUseCase = productoUseCase;
    }

    @GetMapping("")
    public String verCarrito(HttpSession session, Model model) {
        Map<Long, ItemCarrito> carrito = obtenerCarrito(session);

        BigDecimal total = carrito.values().stream().map(ItemCarrito::getSubtotal).reduce(BigDecimal.ZERO,
                BigDecimal::add);
        model.addAttribute("items", carrito.values());
        model.addAttribute("total", total);
        Integer cantidadTotal = carrito.values().stream().mapToInt(ItemCarrito::getCantidad).sum();
        model.addAttribute("cantidadCarrito", cantidadTotal);
        return "carrito/ver";
    }

    @PostMapping("/agregar")
    public String agregar(@RequestParam Long productoId,
            @RequestParam(defaultValue = "1") Integer cantidad,
            @RequestHeader(value = "Referer", required = false) String referer,
            HttpSession session,
            RedirectAttributes redirect) {

        if (cantidad <= 0) {
            cantidad = 1;
        }

        Producto producto = productoUseCase.buscarPorId(productoId);
        Map<Long, ItemCarrito> carrito = obtenerCarrito(session);

        ItemCarrito itemExistente = carrito.get(productoId);
        Integer cantidadActual = (itemExistente != null) ? itemExistente.getCantidad() : 0;
        Integer nuevaCantidad = cantidadActual + cantidad;

        if (!producto.stockSuficiente(nuevaCantidad)) {
            redirect.addFlashAttribute("error", "No hay suficiente stock para el producto: " + producto.getNombre()
                    + ". Stock disponible: " + producto.getCantidadDisponible());
            return redirigirOrigen(referer, redirect, false);
        }

        if (itemExistente != null) {
            itemExistente.setCantidad(nuevaCantidad);
        } else {
            carrito.put(productoId, new ItemCarrito(producto, cantidad));
        }

        session.setAttribute("carrito", carrito);
        return redirigirOrigen(referer, redirect, true);
    }

    @PostMapping("/actualizar")
    public String actualizarCantidad(@RequestParam Long productoId,
            @RequestParam String accion,
            @RequestParam(defaultValue = "normal") String modo,
            @RequestHeader(value = "Referer", required = false) String referer,
            HttpSession session,
            RedirectAttributes redirect,
            Model model) {

        Map<Long, ItemCarrito> carrito = obtenerCarrito(session);
        ItemCarrito item = carrito.get(productoId);
        String mensajeError = null;

        if (item != null) {
            if ("sumar".equals(accion)) {
                Producto productoActual = productoUseCase.buscarPorId(productoId);
                Integer siguiente = item.getCantidad() + 1;
                if (productoActual.stockSuficiente(siguiente)) {
                    item.setCantidad(siguiente);
                } else {
                    mensajeError = "Alcanzaste el maximo disponible ("
                            + productoActual.getCantidadDisponible() + "uds)" + productoActual.getNombre();
                }
            } else if ("restar".equals(accion)) {
                if (item.getCantidad() > 1) {
                    item.setCantidad(item.getCantidad() - 1);
                } else {
                    carrito.remove(productoId);
                }
            }
            session.setAttribute("carrito", carrito);
        }

        if ("ajax".equals(modo)) {
            actualizarAtributosCarrito(session, model);
            if (mensajeError != null) {
                model.addAttribute("error", mensajeError);
            }
            return "fragments/header :: contenidoSidebar";
        }

        if (mensajeError != null) {
            redirect.addFlashAttribute("error", mensajeError);
        }

        return redirigirOrigen(referer, redirect, true);

    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id,
            @RequestHeader(value = "Referer", required = false) String referer,
            @RequestParam(defaultValue = "normal") String modo,
            HttpSession session, 
            Model model,
            RedirectAttributes redirect) {

        Map<Long, ItemCarrito> carrito = obtenerCarrito(session);
        carrito.remove(id);
        session.setAttribute("carrito", carrito);

        if ("ajax".equals(modo)) {
            actualizarAtributosCarrito(session, model);
            return "fragments/header :: contenidoSidebar";
        }

        return redirigirOrigen(referer, redirect, true);
    }

    @PostMapping("/vaciar")
    public String vaciarCarrito(@RequestHeader(value = "Referer", required = false) String referer, HttpSession session,
            RedirectAttributes redirect) {
        session.removeAttribute("carrito");
        redirect.addFlashAttribute("mensaje", "El carrito se ha vaciado");
        return redirigirOrigen(referer, redirect, false);
    }

    private void actualizarAtributosCarrito(HttpSession session, Model model) {
        Map<Long, ItemCarrito> carrito = obtenerCarrito(session);
        if (carrito.isEmpty()) {
            model.addAttribute("carritoItems", Collections.emptyList());
            model.addAttribute("carritoTotal", BigDecimal.ZERO);
            model.addAttribute("cantidadCarrito", 0);
        } else {
            BigDecimal total = carrito.values().stream().map(ItemCarrito::getSubtotal).reduce(BigDecimal.ZERO,
                    BigDecimal::add);
            Integer cantidad = carrito.values().stream().mapToInt(ItemCarrito::getCantidad).sum();
            model.addAttribute("carritoItems", carrito.values());
            model.addAttribute("carritoTotal", total);
            model.addAttribute("cantidadCarrito", cantidad);
        }
    }

    private String redirigirOrigen(String referer, RedirectAttributes redirect, boolean abrirSideBar) {
        if (referer != null) {
            try {
                URI uri = URI.create(referer);
                String path = uri.getPath();
                String query = uri.getQuery();

                if ("/carrito".equals(path)) {
                    return "redirect:/carrito";
                }
                if (abrirSideBar) {
                    redirect.addFlashAttribute("abrirCarrito", true);
                }
                if (path != null && path.startsWith("/")) {
                    return "redirect:" + path + (query != null ? "?" + query : "");
                }
            } catch (IllegalArgumentException ignored) {

            }
        }

        if (abrirSideBar) {
            redirect.addFlashAttribute("abrirCarrito", true);
        }

        return "redirect:/";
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
