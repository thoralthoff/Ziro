package com.projeto.sistema.controllers;

import com.projeto.sistema.exception.NegocioException;
import com.projeto.sistema.models.Entrada;
import com.projeto.sistema.models.ItemEntrada;
import com.projeto.sistema.repositories.FornecedorRepository;
import com.projeto.sistema.repositories.FuncionarioRepository;
import com.projeto.sistema.services.EntradaService;
import com.projeto.sistema.services.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
@SessionAttributes("listaItemEntrada")
public class EntradaController {

    private static final String CADASTRO_VIEW =
            "admin/entradas/cadastro";

    private static final String LISTA_VIEW =
            "admin/entradas/lista";

    @Autowired
    private EntradaService entradaService;

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @ModelAttribute("listaItemEntrada")
    public List<ItemEntrada> listaItemEntrada() {
        return new ArrayList<>();
    }

    // =========================
    // TELA CADASTRO
    // =========================
    @GetMapping("/cadastroEntrada")
    public ModelAndView cadastrar(
            Entrada entrada,
            ItemEntrada itemEntrada,
            @ModelAttribute("listaItemEntrada")
            List<ItemEntrada> lista) {

        return tela(
                entrada,
                itemEntrada,
                lista);
    }

    // =========================
    // LISTAR
    // =========================
    @GetMapping("/listarEntrada")
    public ModelAndView listar() {

        ModelAndView mv =
                new ModelAndView(LISTA_VIEW);

        mv.addObject(
                "listaEntradas",
                entradaService.listarTodas());

        return mv;
    }

    // =========================
    // ADICIONAR ITEM
    // =========================
    @PostMapping("/entrada/item/adicionar")
    public ModelAndView adicionarItem(
            Entrada entrada,
            ItemEntrada itemEntrada,
            @ModelAttribute("listaItemEntrada")
            List<ItemEntrada> lista) {

        try {

            entradaService.adicionarItem(
                    entrada,
                    lista,
                    itemEntrada);

            return tela(
                    entrada,
                    new ItemEntrada(),
                    lista);

        } catch (NegocioException e) {

            return erro(
                    e.getMessage(),
                    entrada,
                    itemEntrada,
                    lista);
        }
    }

    // =========================
    // EDITAR ITEM
    // =========================
    @PostMapping("/entrada/item/editar")
    public ModelAndView editarItemSalvar(

            @RequestParam Integer indexEdicao,

            Entrada entrada,

            ItemEntrada itemEntrada,

            @ModelAttribute("listaItemEntrada")
            List<ItemEntrada> lista) {

        try {

            entradaService.editarItem(
                    entrada,
                    lista,
                    itemEntrada,
                    indexEdicao);

            return tela(
                    entrada,
                    new ItemEntrada(),
                    lista);

        } catch (NegocioException e) {

            ModelAndView mv =
                    erro(
                            e.getMessage(),
                            entrada,
                            itemEntrada,
                            lista);

            mv.addObject(
                    "indexEdicao",
                    indexEdicao);

            return mv;
        }
    }

    // =========================
    // SALVAR ENTRADA
    // =========================
    @PostMapping("/entrada/salvar")
    public ModelAndView salvarEntrada(

            @Valid Entrada entrada,

            BindingResult resultEntrada,

            @ModelAttribute("listaItemEntrada")
            List<ItemEntrada> lista) {

        if (resultEntrada.hasErrors()) {

            return tela(
                    entrada,
                    new ItemEntrada(),
                    lista);
        }

        try {

            entradaService.salvarEntrada(
                    entrada,
                    lista);

            lista.clear();

            ModelAndView mv =
                    tela(
                            new Entrada(),
                            new ItemEntrada(),
                            lista);

            mv.addObject(
                    "success",
                    true);

            return mv;

        } catch (NegocioException e) {

            return erro(
                    e.getMessage(),
                    entrada,
                    new ItemEntrada(),
                    lista);
        }
    }

    // =========================
    // EDITAR ITEM TELA
    // =========================
    @GetMapping("/editarItemEntrada/{index}")
    public ModelAndView editarItem(

            @PathVariable int index,

            Entrada entrada,

            @ModelAttribute("listaItemEntrada")
            List<ItemEntrada> lista) {

        try {

            ItemEntrada item =
                    entradaService.buscarItem(
                            lista,
                            index);

            ModelAndView mv =
                    tela(
                            entrada,
                            item,
                            lista);

            mv.addObject(
                    "indexEdicao",
                    index);

            return mv;

        } catch (NegocioException e) {

            return erro(
                    e.getMessage(),
                    entrada,
                    new ItemEntrada(),
                    lista);
        }
    }

    @GetMapping("/removerItemEntrada/{index}")
    public ModelAndView removerItem(

            @PathVariable int index,

            Entrada entrada,

            @ModelAttribute("listaItemEntrada")
            List<ItemEntrada> lista) {

        try {

            entradaService.removerItem(
                    entrada,
                    lista,
                    index);

            return tela(
                    entrada,
                    new ItemEntrada(),
                    lista);

        } catch (NegocioException e) {

            return erro(
                    e.getMessage(),
                    entrada,
                    new ItemEntrada(),
                    lista);
        }
    }

    // =========================
    // MÉTODOS AUXILIARES
    // =========================
    private ModelAndView tela(
            Entrada entrada,
            ItemEntrada item,
            List<ItemEntrada> lista) {

        ModelAndView mv =
                new ModelAndView(CADASTRO_VIEW);

        mv.addObject(
                "entrada",
                entrada);

        mv.addObject(
                "itemEntrada",
                item);

        mv.addObject(
                "listaItemEntrada",
                lista);

        carregarCombos(mv);

        return mv;
    }

    private void carregarCombos(
            ModelAndView mv) {

        mv.addObject(
                "listaFuncionarios",
                funcionarioRepository.findAll());

        mv.addObject(
                "listaFornecedores",
                fornecedorRepository.findAll());

        mv.addObject(
                "listaProdutos",
                produtoService.listarTodos());
    }

    private ModelAndView erro(
            String mensagem,
            Entrada entrada,
            ItemEntrada item,
            List<ItemEntrada> lista) {

        ModelAndView mv =
                tela(
                        entrada,
                        item,
                        lista);

        mv.addObject(
                "erro",
                mensagem);

        return mv;
    }
}