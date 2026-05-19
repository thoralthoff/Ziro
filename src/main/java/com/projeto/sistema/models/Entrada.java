package com.projeto.sistema.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "entrada")
public class Entrada implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 255, message = "Observação deve ter no máximo 255 caracteres")
    private String obs;

    @NotNull(message = "Valor total é obrigatório")
    private Double valorTotal = 0.0;

    @NotNull(message = "Quantidade total é obrigatória")
    @Column(nullable = false)
    private Double quantidadeTotal = 0.0;

    //@NotNull(message = "Data da entrada é obrigatória")
    @Column(nullable = false)
    private LocalDateTime dataEntrada;

    @NotNull(message = "Fornecedor é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fornecedor_id", nullable = false)
    private Fornecedor fornecedor;

    @NotNull(message = "Funcionário é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "funcionario_id", nullable = false)
    private Funcionario funcionario;
}