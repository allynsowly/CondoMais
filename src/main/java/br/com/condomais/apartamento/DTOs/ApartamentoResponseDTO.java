package br.com.condomais.apartamento.DTOs;

import java.util.List;

import br.com.condomais.morador.DTOs.MoradorInfoDTO;
import lombok.Data;

@Data
public class ApartamentoResponseDTO {

    private Long id;
    private int numero;
    private int andar;
    private int bloco;
    private List<MoradorInfoDTO> moradores;
    
}