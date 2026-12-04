package br.com.condomais.reserva.DTOs;

import java.time.LocalDate;
import java.time.LocalTime;

import br.com.condomais.reserva.enums.ReservaStatusEnum;
import jakarta.validation.constraints.FutureOrPresent;
import lombok.Data;

@Data
public class ReservaUpdateDTO {

    private Long areaComumId;

    @FutureOrPresent
    private LocalDate data;

    private LocalTime horarioInicio;
    
    private LocalTime horarioFim;

    private ReservaStatusEnum status;
}