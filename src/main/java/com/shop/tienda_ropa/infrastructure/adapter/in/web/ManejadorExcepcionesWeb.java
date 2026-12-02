package com.shop.tienda_ropa.infrastructure.adapter.in.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import com.shop.tienda_ropa.domain.exception.RecursoNoEncontradoException;
import com.shop.tienda_ropa.domain.exception.ReglaNegocioException;

@ControllerAdvice
public class ManejadorExcepcionesWeb {

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ModelAndView manejarNoEncontrado(RecursoNoEncontradoException e) {
        return construirVistaError(
                HttpStatus.NOT_FOUND,
                "404",
                "Recurso no encontrado",
                e.getMessage()
        );
    }

    @SuppressWarnings("deprecation")
    @ExceptionHandler(ReglaNegocioException.class)
    public ModelAndView manejarReglaNegocio(ReglaNegocioException e) {
        return construirVistaError(
                HttpStatus.UNPROCESSABLE_ENTITY,
                "422",
                "Operación no permitida",
                e.getMessage()
        );
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ModelAndView manejarIntegridadDatos(DataIntegrityViolationException e) {
        return construirVistaError(
                HttpStatus.CONFLICT,
                "409",
                "Conflicto de datos",
                "No se pudo completar la operación porque los datos entran en conflicto con otro registro existente."
        );
    }

    private ModelAndView construirVistaError(HttpStatus status, String codigo, String titulo, String mensaje) {
        ModelAndView mav = new ModelAndView("error/error");
        mav.setStatus(status);
        mav.addObject("codigo", codigo);
        mav.addObject("titulo", titulo);
        mav.addObject("mensaje", mensaje);
        return mav;
    }
}