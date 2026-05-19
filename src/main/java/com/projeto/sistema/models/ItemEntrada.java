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
@Table(name = "item_entrada")
public class ItemEntrada implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Quantidade é obrigatória")
    @Column(nullable = false)
    private Double quantidade;

//    @NotNull(message = "Valor de venda é obrigatório")
    @Column(nullable = false)
    private Double valor;

//    @NotNull(message = "Valor de custo é obrigatório")
    @Column(nullable = false)
    private Double valorCusto;

//    @NotNull(message = "Entrada é obrigatória")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrada_id", nullable = false)
    private Entrada entrada;

    @NotNull(message = "Produto é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false)
//    private Produto produto;
    private Produto produto = new Produto();
}