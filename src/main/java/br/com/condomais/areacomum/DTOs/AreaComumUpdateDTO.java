package br.com.condomais.areacomum.DTOs;

import java.time.LocalTime;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AreaComumUpdateDTO {

    @Size(min = 1, max = 40)
    private String nome;

    @Positive
    private Integer capacidade;

    private LocalTime horarioFuncionamento;
}