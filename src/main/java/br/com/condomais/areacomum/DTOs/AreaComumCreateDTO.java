package br.com.condomais.areacomum.DTOs;

import java.time.LocalTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AreaComumCreateDTO {

    @NotBlank
    @Size(max = 40)
    private String nome;

    @NotNull
    @Positive
    private Integer capacidade;

    @NotNull
    private LocalTime horarioFuncionamento;
}