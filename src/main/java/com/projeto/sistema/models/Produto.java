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
@Table(name = "produto")
public class Produto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 150, message = "Nome deve ter entre 2 e 150 caracteres")
    @Column(nullable = false)
    private String nome;

    @Size(min = 4, max = 50, message = "Código de barras deve ter entre 4 e 50 caracteres")
    @Column(unique = true)
    private String codigoBarras;

    @NotBlank(message = "Unidade de medida é obrigatória")
    @Size(min = 2, max = 20, message = "Unidade deve ter entre 2 e 20 caracteres")
    @Column(nullable = false)
    private String unidadeMedida;

    @NotNull(message = "Estoque é obrigatório")
    @Column(nullable = false)
    private Double estoque = 0.0;

    @NotNull(message = "Preço de custo é obrigatório")
    @Column(nullable = false)
    private Double precoCusto = 0.0;

    @NotNull(message = "Preço de venda é obrigatório")
    @Column(nullable = false)
    private Double precoVenda = 0.0;

    @NotNull(message = "Lucro é obrigatório")
    @Column(nullable = false)
    private Double lucro = 0.0;

    @NotNull(message = "Margem de lucro é obrigatória")
    @Column(nullable = false)
    private Double margemLucro = 0.0;
}