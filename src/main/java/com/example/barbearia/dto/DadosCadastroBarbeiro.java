package com.example.barbearia.dto;

import com.example.barbearia.enums.Especialidade;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroBarbeiro(

        @NotBlank
        String nome,

        @NotNull
        Especialidade especialidade) {
}
