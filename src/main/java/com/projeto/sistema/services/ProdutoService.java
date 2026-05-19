package com.projeto.sistema.services;

import com.projeto.sistema.models.Produto;
import com.projeto.sistema.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Iterable<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        Optional<Produto> produto = produtoRepository.findById(id);
        return produto.orElse(null);
    }

    public void salvar(Produto produto) {

        double custo = produto.getPrecoCusto();
        double venda = produto.getPrecoVenda();

        double lucro = venda - custo;
        double margem = 0;

        if (custo > 0) {
            margem = (lucro / custo) * 100;
        }

        produto.setLucro(lucro);
        produto.setMargemLucro(margem);

        produtoRepository.saveAndFlush(produto);
    }

    public void remover(Long id) {
        Optional<Produto> produto = produtoRepository.findById(id);
        produto.ifPresent(produtoRepository::delete);
    }
}