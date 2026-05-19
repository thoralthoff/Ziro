package com.projeto.sistema.repositories;

import com.projeto.sistema.models.Cliente;
import com.projeto.sistema.models.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
