package com.projeto.sistema.controllers;

import com.projeto.sistema.models.Cidade;
import com.projeto.sistema.models.Funcionario;
import com.projeto.sistema.repositories.CidadeRepository;
import com.projeto.sistema.services.FuncionarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class FuncionarioController {

    @Autowired
    private FuncionarioService funcionarioService;

    @Autowired
    private CidadeRepository cidadeRepository;

    @GetMapping("/cadastroFuncionario")
    public ModelAndView cadastrar(Funcionario funcionario) {
        ModelAndView mv = new ModelAndView("admin/funcionarios/cadastro");
        mv.addObject("funcionario", funcionario);
        mv.addObject("listaCidades", cidadeRepository.findAll());
        return mv;
    }

    @GetMapping("/listarFuncionario")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("admin/funcionarios/lista");
        mv.addObject("listaFuncionarios", funcionarioService.listarTodos());
        return mv;
    }

    @GetMapping("/editarFuncionario/{id}")
    public ModelAndView editar(@PathVariable("id") Long id) {
        Funcionario funcionario = funcionarioService.buscarPorId(id);
        return cadastrar(funcionario);
    }

    @GetMapping("/removerFuncionario/{id}")
    public ModelAndView remover(@PathVariable("id") Long id) {
        funcionarioService.remover(id);
        return listar();
    }

//    @PostMapping("/salvarFuncionario")
//    public ModelAndView salvar(Funcionario funcionario, BindingResult result) {
//        if (result.hasErrors()) {
//            return cadastrar(funcionario);
//        }
//        funcionarioService.salvar(funcionario);
//        return cadastrar(new Funcionario());
//    }

    @PostMapping("/salvarFuncionario")
    public ModelAndView salvar(@Valid Funcionario funcionario, BindingResult result) {
        if (result.hasErrors()) {
            return cadastrar(funcionario);
        }
        funcionarioService.salvar(funcionario);
        ModelAndView mv = cadastrar(new Funcionario());
        mv.addObject("success", true);
        return mv;
    }
}