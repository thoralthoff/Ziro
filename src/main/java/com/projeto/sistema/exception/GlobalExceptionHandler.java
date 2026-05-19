package com.projeto.sistema.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NegocioException.class)
    public ModelAndView handleNegocio(NegocioException e) {
        ModelAndView mv = new ModelAndView("erro");
        mv.addObject("mensagem", e.getMessage());
        return mv;
    }
}
