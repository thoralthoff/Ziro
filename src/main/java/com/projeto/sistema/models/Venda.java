package com.projeto.sistema.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "venda")
public class Venda implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 255, message = "Observação deve ter no máximo 255 caracteres")
    private String obs;

    @NotNull(message = "Valor total é obrigatório")
    @Column(nullable = false)
    private Double valorTotal = 0.0;

    @NotNull(message = "Quantidade total é obrigatória")
    @Column(nullable = false)
    private Double quantidadeTotal = 0.0;

    @NotNull(message = "Data da venda é obrigatória")
    @Column(nullable = false)
    private Date dataVenda = new Date();

    @NotNull(message = "Cliente é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @NotNull(message = "Funcionário é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "funcionario_id", nullable = false)
    private Funcionario funcionario;
}