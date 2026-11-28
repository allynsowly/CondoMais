package br.com.condomais.morador.DTOs;

public record MoradorInfoDTO (
    Long id,
    Integer numero,
    Integer andar,
    Integer bloco
){}
