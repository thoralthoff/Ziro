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
@Table(name = "estado")
public class Estado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do estado é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, unique = true)
    private String nome;

    @NotBlank(message = "Sigla é obrigatória")
    @Size(min = 2, max = 2, message = "Sigla deve ter exatamente 2 caracteres")
    @Column(nullable = false, unique = true, length = 2)
    private String sigla;
}