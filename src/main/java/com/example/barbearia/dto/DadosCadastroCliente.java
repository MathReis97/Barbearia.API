package com.example.barbearia.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;

public record DadosCadastroCliente(

        @NotBlank
        String nome,

        @NotBlank
        String telefone,

        @Email
        @NotBlank
        String email) {
}
