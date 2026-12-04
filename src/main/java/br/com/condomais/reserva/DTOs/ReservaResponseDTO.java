package br.com.condomais.reserva.DTOs;

import java.time.LocalDate;
import java.time.LocalTime;

import br.com.condomais.areacomum.DTOs.AreaComumInfoDTO;
import br.com.condomais.morador.DTOs.MoradorInfoDTO;
import br.com.condomais.reserva.enums.ReservaStatusEnum;
import lombok.Data;

@Data
public class ReservaResponseDTO {

    private Long id;
    private AreaComumInfoDTO areaComum;
    private MoradorInfoDTO morador;
    private LocalDate data;
    private LocalTime horarioInicio;
    private LocalTime horarioFim;
    private ReservaStatusEnum status;
}