package com.projeto.sistema.services;

import com.projeto.sistema.models.Venda;
import com.projeto.sistema.models.ItemVenda;
import com.projeto.sistema.models.Produto;
import com.projeto.sistema.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VendaService {

    @Autowired
    private VendaRepository vendaRepository;
    @Autowired
    private ItemVendaRepository itemVendaRepository;
    @Autowired
    private ProdutoRepository produtoRepository;

//    private List<ItemVenda> listaItemVenda = new ArrayList<>();

    public Iterable<Venda> listarTodas() {
        return vendaRepository.findAll();
    }

    public Venda buscarPorId(Long id) {
        return vendaRepository.findById(id).orElse(null);
    }

//    public void adicionarItem(Venda venda, ItemVenda itemVenda) {
//
//        itemVenda.setValor(itemVenda.getProduto().getPrecoVenda());
//
//        itemVenda.setSubtotal(
//                itemVenda.getValor() * itemVenda.getQuantidade()
//        );
//
//        listaItemVenda.add(itemVenda);
//
//        calcularTotais(venda);
//    }

    public void salvarVendaComLista(Venda venda, List<ItemVenda> lista) {

        // valida primeiro
        for (ItemVenda it : lista) {
            Produto produto = produtoRepository.findById(it.getProduto().getId()).get();

            if (produto.getEstoque() < it.getQuantidade()) {
                throw new RuntimeException(
                        "Produto: " + produto.getNome() +
                                " | Estoque disponível: " + produto.getEstoque()
                );
            }
        }

        // agora sim salva
        vendaRepository.saveAndFlush(venda);

        for (ItemVenda it : lista) {
            it.setVenda(venda);
            itemVendaRepository.saveAndFlush(it);

            Produto produto = produtoRepository.findById(it.getProduto().getId()).get();

            produto.setEstoque(produto.getEstoque() - it.getQuantidade());
            produtoRepository.saveAndFlush(produto);
        }
    }
}