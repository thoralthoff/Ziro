package com.projeto.sistema.services;

import com.projeto.sistema.models.Funcionario;
import com.projeto.sistema.repositories.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    public Iterable<Funcionario> listarTodos() {
        return funcionarioRepository.findAll();
    }

    public Funcionario buscarPorId(Long id) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(id);
        return funcionario.orElse(null);
    }

    public void salvar(Funcionario funcionario) {
        funcionarioRepository.saveAndFlush(funcionario);
    }

    public void remover(Long id) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(id);
        funcionario.ifPresent(funcionarioRepository::delete);
    }
}