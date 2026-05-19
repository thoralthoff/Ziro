package com.projeto.sistema.services;

import com.projeto.sistema.models.Estado;
import com.projeto.sistema.repositories.EstadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EstadoService {

    @Autowired
    private EstadoRepository estadoRepository;

    public Iterable<Estado> listarTodos() {
        return estadoRepository.findAll();
    }

    public Estado buscarPorId(Long id) {
        Optional<Estado> estado = estadoRepository.findById(id);
        return estado.orElse(null);
    }

    public void salvar(Estado estado) {
        estadoRepository.saveAndFlush(estado);
    }

    public void remover(Long id) {
        Optional<Estado> estado = estadoRepository.findById(id);
        estado.ifPresent(estadoRepository::delete);
    }
}