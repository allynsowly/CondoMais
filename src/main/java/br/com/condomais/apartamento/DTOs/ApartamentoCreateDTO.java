package br.com.condomais.apartamento.DTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class ApartamentoCreateDTO {

    @NotNull
    @Positive
    private Integer numero;

    @NotNull
    @Positive
    private Integer bloco;

    @NotNull
    @PositiveOrZero
    private Integer andar;
}