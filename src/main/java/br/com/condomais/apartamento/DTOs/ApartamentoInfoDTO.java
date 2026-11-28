package br.com.condomais.apartamento.DTOs;

public record ApartamentoInfoDTO (
    Long id, 
    int numero, 
    int andar, 
    int bloco
) {}
