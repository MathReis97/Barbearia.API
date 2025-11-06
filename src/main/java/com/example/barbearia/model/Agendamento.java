package com.example.barbearia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "Agendametos")
@Entity(name = "Agendamentos")
@AllArgsConstructor
@Getter
@EqualsAndHashCode

public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataHora;
    private String status;

    public Agendamento() {
        this.dataHora = getDataHora();
        this.status = getStatus();
    }
}
