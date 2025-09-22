package br.com.fiap.Apostas.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record CriarApostadorDTO(
        @NotBlank(message = "O nome não pode ser vazio.")
        String nome,

        @NotBlank(message = "O email não pode ser vazio.")
        @Email(message = "O email fornecido é inválido.")
        String email,

        @NotBlank(message = "O CPF não pode ser vazio.")
        @Size(min = 11, max = 11, message = "O CPF deve conter 11 dígitos.")
        String cpf,

        @NotNull(message = "A data de nascimento não pode ser nula.")
        @Past(message = "A data de nascimento deve ser no passado.")
        LocalDate dataNascimento
) {}