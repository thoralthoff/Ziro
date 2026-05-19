package com.projeto.sistema.controllers;

import com.projeto.sistema.models.Cidade;
import com.projeto.sistema.models.Estado;
import com.projeto.sistema.repositories.EstadoRepository;
import com.projeto.sistema.services.CidadeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class CidadeController {

    @Autowired
    private CidadeService cidadeService;

    @Autowired
    private EstadoRepository estadoRepository;

    @GetMapping("/cadastroCidade")
    public ModelAndView cadastrar(Cidade cidade) {
        ModelAndView mv = new ModelAndView("admin/cidades/cadastro");
        mv.addObject("cidade", cidade);
        mv.addObject("listaEstados", estadoRepository.findAll());
        return mv;
    }

    @GetMapping("/listarCidade")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("admin/cidades/lista");
        mv.addObject("listaCidades", cidadeService.listarTodas());
        return mv;
    }

    @GetMapping("/editarCidade/{id}")
    public ModelAndView editar(@PathVariable("id") Long id) {
        Cidade cidade = cidadeService.buscarPorId(id);
        return cadastrar(cidade);
    }

    @GetMapping("/removerCidade/{id}")
    public ModelAndView remover(@PathVariable("id") Long id) {
        cidadeService.remover(id);
        return listar();
    }

//    @PostMapping("/salvarCidade")
//    public ModelAndView salvar(@Valid Cidade cidade, BindingResult result) {
//        if (result.hasErrors()) {
//            return cadastrar(cidade);
//        }
//        cidadeService.salvar(cidade);
//        return cadastrar(new Cidade());
//    }

    @PostMapping("/salvarCidade")
    public ModelAndView salvar(@Valid Cidade cidade, BindingResult result) {
        if (result.hasErrors()) {
            return cadastrar(cidade);
        }
        cidadeService.salvar(cidade);
        ModelAndView mv = cadastrar(new Cidade());
        mv.addObject("success", true); // flag que indica sucesso
        return mv;
    }
}