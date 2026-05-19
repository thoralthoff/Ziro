package com.projeto.sistema.controllers;

import com.projeto.sistema.models.Cliente;
import com.projeto.sistema.models.Funcionario;
import com.projeto.sistema.repositories.CidadeRepository;
import com.projeto.sistema.services.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private CidadeRepository cidadeRepository;

    @GetMapping("/cadastroCliente")
    public ModelAndView cadastrar(Cliente cliente) {
        ModelAndView mv = new ModelAndView("admin/clientes/cadastro");
        mv.addObject("cliente", cliente);
        mv.addObject("listaCidades", cidadeRepository.findAll());
        return mv;
    }

    @GetMapping("/listarCliente")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("admin/clientes/lista");
        mv.addObject("listaClientes", clienteService.listarTodos());
        return mv;
    }

    @GetMapping("/editarCliente/{id}")
    public ModelAndView editar(@PathVariable("id") Long id) {
        Cliente cliente = clienteService.buscarPorId(id);
        return cadastrar(cliente);
    }

    @GetMapping("/removerCliente/{id}")
    public ModelAndView remover(@PathVariable("id") Long id) {
        clienteService.remover(id);
        return listar();
    }

//    @PostMapping("/salvarCliente")
//    public ModelAndView salvar(Cliente cliente, BindingResult result) {
//        if (result.hasErrors()) {
//            return cadastrar(cliente);
//        }
//        clienteService.salvar(cliente);
//        return cadastrar(new Cliente());
//    }

    @PostMapping("/salvarCliente")
    public ModelAndView salvar(@Valid Cliente cliente, BindingResult result) {
        if (result.hasErrors()) {
            return cadastrar(cliente);
        }
        clienteService.salvar(cliente);
        ModelAndView mv = cadastrar(new Cliente());
        mv.addObject("success", true);
        return mv;
    }
}