package com.example.barbearia.model;


import com.example.barbearia.dto.DadosCadastroBarbeiro;
import com.example.barbearia.enums.Especialidade;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name = "Barbeiros")
@Entity(name = "Barbeiros")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@EqualsAndHashCode(of = "id")

public class Barbeiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;

    private boolean ativo;

    public Barbeiro (DadosCadastroBarbeiro dados) {
        this.nome = dados.nome();
        this.especialidade = dados.especialidade();
    }

    public void excluir() {
        this.ativo = false;
    }
}
