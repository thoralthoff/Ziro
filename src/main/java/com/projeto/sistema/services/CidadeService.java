package com.projeto.sistema.services;

import com.projeto.sistema.models.Cidade;
import com.projeto.sistema.repositories.CidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CidadeService {

    @Autowired
    private CidadeRepository cidadeRepository;

    public Iterable<Cidade> listarTodas() {
        return cidadeRepository.findAll();
    }

    public Cidade buscarPorId(Long id) {
        Optional<Cidade> cidade = cidadeRepository.findById(id);
        return cidade.orElse(null);
    }

    public void salvar(Cidade cidade) {
        cidadeRepository.saveAndFlush(cidade);
    }

    public void remover(Long id) {
        Optional<Cidade> cidade = cidadeRepository.findById(id);
        cidade.ifPresent(cidadeRepository::delete);
    }
}