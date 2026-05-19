package com.projeto.sistema.controllers;

import com.projeto.sistema.models.Fornecedor;
import com.projeto.sistema.models.Funcionario;
import com.projeto.sistema.repositories.CidadeRepository;
import com.projeto.sistema.services.FornecedorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class FornecedorController {

    @Autowired
    private FornecedorService fornecedorService;

    @Autowired
    private CidadeRepository cidadeRepository;

    @GetMapping("/cadastroFornecedor")
    public ModelAndView cadastrar(Fornecedor fornecedor) {
        ModelAndView mv = new ModelAndView("admin/fornecedores/cadastro");
        mv.addObject("fornecedor", fornecedor);
        mv.addObject("listaCidades", cidadeRepository.findAll());
        return mv;
    }

    @GetMapping("/listarFornecedor")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("admin/fornecedores/lista");
        mv.addObject("listaFornecedores", fornecedorService.listarTodos());
        return mv;
    }

    @GetMapping("/editarFornecedor/{id}")
    public ModelAndView editar(@PathVariable("id") Long id) {
        Fornecedor fornecedor = fornecedorService.buscarPorId(id);
        return cadastrar(fornecedor);
    }

    @GetMapping("/removerFornecedor/{id}")
    public ModelAndView remover(@PathVariable("id") Long id) {
        fornecedorService.remover(id);
        return listar();
    }

//    @PostMapping("/salvarFornecedor")
//    public ModelAndView salvar(Fornecedor fornecedor, BindingResult result) {
//        if (result.hasErrors()) {
//            return cadastrar(fornecedor);
//        }
//        fornecedorService.salvar(fornecedor);
//        return cadastrar(new Fornecedor());
//    }

    @PostMapping("/salvarFornecedor")
    public ModelAndView salvar(@Valid Fornecedor fornecedor, BindingResult result) {
        if (result.hasErrors()) {
            return cadastrar(fornecedor);
        }
        fornecedorService.salvar(fornecedor);
        ModelAndView mv = cadastrar(new Fornecedor());
        mv.addObject("success", true);
        return mv;
    }
}