package br.com.condomais.areacomum.DTOs;

import java.time.LocalTime;

import lombok.Data;

@Data
public class AreaComumResponseDTO {

    private Long id;
    private String nome;
    private int capacidade;
    private LocalTime horarioFuncionamento;
}