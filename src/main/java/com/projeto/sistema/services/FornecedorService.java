package com.projeto.sistema.services;

import com.projeto.sistema.models.Fornecedor;
import com.projeto.sistema.repositories.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FornecedorService {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    public Iterable<Fornecedor> listarTodos() {
        return fornecedorRepository.findAll();
    }

    public Fornecedor buscarPorId(Long id) {
        Optional<Fornecedor> fornecedor = fornecedorRepository.findById(id);
        return fornecedor.orElse(null);
    }

    public void salvar(Fornecedor fornecedor) {
        fornecedorRepository.saveAndFlush(fornecedor);
    }

    public void remover(Long id) {
        Optional<Fornecedor> fornecedor = fornecedorRepository.findById(id);
        fornecedor.ifPresent(fornecedorRepository::delete);
    }
}