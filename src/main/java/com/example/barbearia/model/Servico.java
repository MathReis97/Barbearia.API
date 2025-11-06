package com.example.barbearia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name = "Servicos")
@Entity(name = "Servicos")
@AllArgsConstructor
@Getter
@EqualsAndHashCode(of = "id")

public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Double preco;
    private String duracao;


    public Servico() {
        this.nome = getNome();
        this.preco = getPreco();
        this.duracao = getDuracao();
    }
}
