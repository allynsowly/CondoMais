package br.com.condomais.apartamento.DTOs;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class ApartamentoUpdateDTO {

    @Positive
    private Integer numero;

    @Positive
    private Integer bloco;

    @PositiveOrZero
    private Integer andar;
}