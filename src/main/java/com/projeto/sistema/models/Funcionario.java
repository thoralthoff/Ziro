package com.projeto.sistema.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "funcionario")
public class Funcionario implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false)
    private String nome;

    @NotBlank(message = "CPF é obrigatório")
    @Size(min = 11, max = 14, message = "CPF deve ter entre 11 e 14 caracteres")
    @Column(unique = true, nullable = false)
    private String cpf;

    @Size(min = 16, max = 16, message = "Telefone deve ter 16 caracteres")
    private String telefone;

    @NotBlank(message = "Endereço é obrigatório")
    @Size(min = 2, max = 150, message = "Endereço deve ter entre 2 e 150 caracteres")
    private String endereco;

    @Size(min = 2, max = 10, message = "Número deve ter no entre 2 e 10 caracteres")
    private String numero;

    @Size(min = 2, max = 10, message = "Bairro deve ter no entre 2 e 10 caracteres")
    private String bairro;

    @Email(message = "Email inválido")
    @Size(max = 100, message = "Email deve ter no máximo 100 caracteres")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Função é obrigatória")
    @Size(min = 2, max = 100, message = "Função deve ter no entre 2 e 100 caracteres")
    private String funcao;

    @NotNull(message = "Cidade é obrigatória")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cidade_id", nullable = false)
    private Cidade cidade;
}