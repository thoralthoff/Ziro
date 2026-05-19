package com.projeto.sistema.controllers;

import com.projeto.sistema.models.Estado;
import com.projeto.sistema.services.EstadoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class EstadoController {

    @Autowired
    private EstadoService estadoService;

    @GetMapping("/cadastroEstado")
    public ModelAndView cadastrar(Estado estado) {
        ModelAndView mv = new ModelAndView("admin/estados/cadastro");
        mv.addObject("estado", estado);
        return mv;
    }

    @GetMapping("/listarEstado")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("admin/estados/lista");
        mv.addObject("listaEstados", estadoService.listarTodos());
        return mv;
    }

    @GetMapping("/editarEstado/{id}")
    public ModelAndView editar(@PathVariable("id") Long id) {
        Estado estado = estadoService.buscarPorId(id);
        return cadastrar(estado);
    }

    @GetMapping("/removerEstado/{id}")
    public ModelAndView remover(@PathVariable("id") Long id) {
        estadoService.remover(id);
        return listar();
    }

//    @PostMapping("/salvarEstado")
//    public ModelAndView salvar(@Valid Estado estado, BindingResult result) {
//        if (result.hasErrors()) {
//            return cadastrar(estado);
//        }
//        estadoService.salvar(estado);
//        return cadastrar(new Estado());
//    }

    @PostMapping("/salvarEstado")
    public ModelAndView salvar(@Valid Estado estado, BindingResult result) {
        if (result.hasErrors()) {
            return cadastrar(estado);
        }
        estadoService.salvar(estado);
        ModelAndView mv = cadastrar(new Estado());
        mv.addObject("success", true); // flag que indica sucesso
        return mv;
    }
}