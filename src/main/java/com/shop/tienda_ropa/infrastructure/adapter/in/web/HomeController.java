package com.shop.tienda_ropa.infrastructure.adapter.in.web;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.shop.tienda_ropa.domain.model.ItemCarrito;
import com.shop.tienda_ropa.domain.port.in.CategoriaUseCase;
import com.shop.tienda_ropa.domain.port.in.ProductoUseCase;

import jakarta.servlet.http.HttpSession;



@Controller 
public class HomeController {
    
    private final ProductoUseCase productoUseCase;
    private final CategoriaUseCase categoriaUseCase;

    public HomeController(ProductoUseCase productoUseCase, CategoriaUseCase categoriaUseCase) {
        this.productoUseCase = productoUseCase;
        this.categoriaUseCase = categoriaUseCase;
    }

    @GetMapping("/")
    public String inicio(@RequestParam(required = false) Long categoriaId, @RequestParam(required = false) String q, Model model, HttpSession session) {

        if(q != null && !q.isBlank()){
            model.addAttribute("productos",productoUseCase.buscarPorTermino(q));
            model.addAttribute("busqueda", q.trim());
        }else if(categoriaId != null){
            model.addAttribute("productos", productoUseCase.listarPorCategoria(categoriaId));
            model.addAttribute("categoriaSeleccionada", categoriaId);
        } else {
            model.addAttribute("productos", productoUseCase.listar());
        }

        model.addAttribute("categorias", categoriaUseCase.listar());
        model.addAttribute("cantidadCarrito", contarUnidadesCarrito(session));
        return "index";
    }

    @SuppressWarnings ("unchecked")
    private int contarUnidadesCarrito(HttpSession session) {
        Map<Long, ItemCarrito> carrito = (Map<Long, ItemCarrito>) session.getAttribute("carrito");
        if (carrito == null) {
            return 0;
        }
        return carrito.values().stream().mapToInt(ItemCarrito::getCantidad).sum();
    }


    
}
