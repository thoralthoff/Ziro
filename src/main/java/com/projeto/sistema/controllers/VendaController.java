package com.projeto.sistema.controllers;

import com.projeto.sistema.models.*;
import com.projeto.sistema.repositories.*;
import com.projeto.sistema.services.VendaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
@SessionAttributes("listaItemVenda")
public class VendaController {

    @Autowired
    private VendaService vendaService;

    @Autowired
    private ProdutoRepository produtoRepository;
    @Autowired
    private FuncionarioRepository funcionarioRepository;
    @Autowired
    private ClienteRepository clienteRepository;

    @ModelAttribute("listaItemVenda")
    public List<ItemVenda> listaItemVenda() {
        return new ArrayList<>();
    }

    @GetMapping("/cadastroVenda")
    public ModelAndView cadastrar(Venda venda, ItemVenda itemVenda,
                                  @ModelAttribute("listaItemVenda") List<ItemVenda> lista){

        ModelAndView mv = new ModelAndView("admin/vendas/cadastro");
        mv.addObject("venda", venda);
        mv.addObject("itemVenda", itemVenda);
        mv.addObject("listaItemVenda", lista);
        mv.addObject("listaFuncionarios", funcionarioRepository.findAll());
        mv.addObject("listaClientes", clienteRepository.findAll());
        mv.addObject("listaProdutos", produtoRepository.findAll());

        return mv;
    }

    @GetMapping("/listarVenda")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("admin/vendas/lista");
        mv.addObject("listaVendas", vendaService.listarTodas());
        return mv;
    }

    @GetMapping("/editarVenda/{id}")
    public ModelAndView editar(@PathVariable("id") Long id,
                               @ModelAttribute("listaItemVenda") List<ItemVenda> lista) {

        Venda venda = vendaService.buscarPorId(id);

        return cadastrar(venda, new ItemVenda(), lista);
    }

    @PostMapping("/salvarVenda")
    public ModelAndView salvar(String acao,
                               @RequestParam(required = false) Integer indexEdicao,
                               @Valid Venda venda, BindingResult resultVenda,
                               @Valid ItemVenda itemVenda, BindingResult resultItem,
                               @ModelAttribute("listaItemVenda") List<ItemVenda> lista) {

        // =========================
        // ADICIONAR ITEM
        // =========================
        if (acao.equals("itens")) {

            if (resultItem.hasErrors()) {
                return cadastrar(venda, itemVenda, lista);
            }

            Produto produto = produtoRepository
                    .findById(itemVenda.getProduto().getId())
                    .get();

            ItemVenda novo = new ItemVenda();

            novo.setProduto(produto);
            novo.setQuantidade(itemVenda.getQuantidade());
            novo.setValor(produto.getPrecoVenda());
            novo.setSubtotal(novo.getValor() * novo.getQuantidade());

            lista.add(novo);

            recalcular(venda, lista);
        }

        // =========================
        // EDITAR ITEM
        // =========================
        else if (acao.equals("editar")) {

            if (resultItem.hasErrors()) {
                return cadastrar(venda, itemVenda, lista);
            }

            if (indexEdicao == null || indexEdicao < 0 || indexEdicao >= lista.size()) {
                return cadastrar(venda, new ItemVenda(), lista); // segurança
            }

            ItemVenda existente = lista.get(indexEdicao);

            Produto produto = produtoRepository
                    .findById(itemVenda.getProduto().getId())
                    .get();

            existente.setQuantidade(itemVenda.getQuantidade());
            existente.setValor(produto.getPrecoVenda());
            existente.setSubtotal(
                    existente.getQuantidade() * existente.getValor()
            );

            recalcular(venda, lista);
        }

        // =========================
        // SALVAR VENDA
        // =========================
        else if (acao.equals("salvar")) {

            // 🚫 NÃO DEIXAR SALVAR SEM ITENS
            if (lista == null || lista.isEmpty()) {
                ModelAndView mv = cadastrar(venda, itemVenda, lista);
                mv.addObject("erro", "Adicione pelo menos um item na venda!");
                return mv;
            }

            try {
                recalcular(venda, lista);

                vendaService.salvarVendaComLista(venda, lista);
                lista.clear();

                ModelAndView mv = cadastrar(new Venda(), new ItemVenda(), lista);
                mv.addObject("success", true);
                return mv;

            } catch (RuntimeException e) {
                ModelAndView mv = cadastrar(venda, itemVenda, lista);
                mv.addObject("erro", e.getMessage());
                return mv;
            }
        }

        return cadastrar(venda, new ItemVenda(), lista);
    }

    private void recalcular(Venda venda, List<ItemVenda> lista) {

        double quantidadeTotal = 0;
        double valorTotal = 0;

        for (ItemVenda it : lista) {
            quantidadeTotal += it.getQuantidade();
            valorTotal += it.getSubtotal();
        }

        venda.setQuantidadeTotal(quantidadeTotal);
        venda.setValorTotal(valorTotal);
    }

    @GetMapping("/editarItemVenda/{index}")
    public ModelAndView editarItem(@PathVariable int index,
                                   Venda venda,
                                   @ModelAttribute("listaItemVenda") List<ItemVenda> lista) {

        ItemVenda item = lista.get(index);

        ModelAndView mv = cadastrar(venda, item, lista);
        mv.addObject("indexEdicao", index); // importante!

        return mv;
    }

    @GetMapping("/removerItemVenda/{index}")
    public ModelAndView removerItem(@PathVariable int index,
                                    Venda venda,
                                    ItemVenda itemVenda,
                                    @ModelAttribute("listaItemVenda") List<ItemVenda> lista) {

        if (index >= 0 && index < lista.size()) {
            lista.remove(index);
        }

        recalcular(venda, lista);

        return cadastrar(venda, new ItemVenda(), lista);
    }
}