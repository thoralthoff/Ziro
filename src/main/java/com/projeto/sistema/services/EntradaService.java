package com.projeto.sistema.services;

import com.projeto.sistema.exception.NegocioException;
import com.projeto.sistema.models.Entrada;
import com.projeto.sistema.models.ItemEntrada;
import com.projeto.sistema.models.Produto;
import com.projeto.sistema.repositories.EntradaRepository;
import com.projeto.sistema.repositories.ItemEntradaRepository;
import com.projeto.sistema.repositories.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EntradaService {

    @Autowired
    private EntradaRepository entradaRepository;

    @Autowired
    private ItemEntradaRepository itemEntradaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    // =========================
    // ADICIONAR ITEM
    // =========================
    public void adicionarItem(
            Entrada entrada,
            List<ItemEntrada> lista,
            ItemEntrada itemEntrada) {

        validarItem(itemEntrada);

        Produto produto = buscarProduto(
                itemEntrada.getProduto().getId());

        ItemEntrada novo = criarItem(
                produto,
                itemEntrada.getQuantidade());

        lista.add(novo);

        calcularTotais(entrada, lista);
    }

    // =========================
    // EDITAR ITEM
    // =========================
    public void editarItem(
            Entrada entrada,
            List<ItemEntrada> lista,
            ItemEntrada itemEntrada,
            int index) {

        validarIndex(lista, index);

        validarItem(itemEntrada);

        Produto produto = buscarProduto(
                itemEntrada.getProduto().getId());

        ItemEntrada existente = lista.get(index);

        existente.setProduto(produto);
        existente.setQuantidade(itemEntrada.getQuantidade());
        existente.setValorCusto(produto.getPrecoCusto());
        existente.setValor(produto.getPrecoVenda());

        calcularTotais(entrada, lista);
    }

    // =========================
    // REMOVER ITEM
    // =========================
    public void removerItem(
            Entrada entrada,
            List<ItemEntrada> lista,
            int index) {

        validarIndex(lista, index);

        lista.remove(index);

        calcularTotais(entrada, lista);
    }

    // =========================
    // BUSCAR ITEM
    // =========================
    public ItemEntrada buscarItem(
            List<ItemEntrada> lista,
            int index) {

        validarIndex(lista, index);

        return lista.get(index);
    }

    // =========================
    // CALCULAR TOTAIS
    // =========================
    public void calcularTotais(
            Entrada entrada,
            List<ItemEntrada> lista) {

        double quantidadeTotal = 0;
        double valorTotal = 0;

        for (ItemEntrada item : lista) {

            quantidadeTotal += item.getQuantidade();

            valorTotal +=
                    item.getValorCusto() *
                            item.getQuantidade();
        }

        entrada.setQuantidadeTotal(quantidadeTotal);
        entrada.setValorTotal(valorTotal);
    }

    // =========================
    // SALVAR ENTRADA
    // =========================
    @Transactional
    public void salvarEntrada(
            Entrada entrada,
            List<ItemEntrada> lista) {

        validarLista(lista);

        prepararEntrada(entrada, lista);

        entradaRepository.save(entrada);

        salvarItens(entrada, lista);
    }

    // =========================
    // LISTAR
    // =========================
    public List<Entrada> listarTodas() {
        return entradaRepository.findAll();
    }

    // =========================
    // MÉTODOS PRIVADOS
    // =========================

    private void validarItem(ItemEntrada item) {

        if (item.getProduto() == null ||
                item.getProduto().getId() == null) {

            throw new NegocioException(
                    "Produto obrigatório");
        }

        if (item.getQuantidade() == null ||
                item.getQuantidade() <= 0) {

            throw new NegocioException(
                    "Quantidade deve ser maior que zero");
        }
    }

    private void validarIndex(
            List<ItemEntrada> lista,
            int index) {

        if (index < 0 || index >= lista.size()) {

            throw new NegocioException(
                    "Item inválido");
        }
    }

    private void validarLista(
            List<ItemEntrada> lista) {

        if (lista == null || lista.isEmpty()) {

            throw new NegocioException(
                    "Adicione pelo menos um item");
        }
    }

    private Produto buscarProduto(Long id) {

        return produtoRepository.findById(id)
                .orElseThrow(() ->
                        new NegocioException(
                                "Produto não encontrado"));
    }

    private ItemEntrada criarItem(
            Produto produto,
            Double quantidade) {

        ItemEntrada item = new ItemEntrada();

        item.setProduto(produto);
        item.setQuantidade(quantidade);
        item.setValorCusto(produto.getPrecoCusto());
        item.setValor(produto.getPrecoVenda());

        return item;
    }

    private void prepararEntrada(
            Entrada entrada,
            List<ItemEntrada> lista) {

        if (entrada.getDataEntrada() == null) {

            entrada.setDataEntrada(
                    LocalDateTime.now());
        }

        calcularTotais(entrada, lista);
    }

    private void salvarItens(
            Entrada entrada,
            List<ItemEntrada> lista) {

        for (ItemEntrada item : lista) {

            salvarItem(entrada, item);

            atualizarProduto(item);
        }
    }

    private void salvarItem(
            Entrada entrada,
            ItemEntrada item) {

        item.setEntrada(entrada);

        itemEntradaRepository.save(item);
    }

    private void atualizarProduto(
            ItemEntrada item) {

        Produto produto = buscarProduto(
                item.getProduto().getId());

        produto.setEstoque(
                produto.getEstoque() +
                        item.getQuantidade());

        produto.setPrecoCusto(
                item.getValorCusto());

        produto.setPrecoVenda(
                item.getValor());

        produtoRepository.save(produto);
    }
}