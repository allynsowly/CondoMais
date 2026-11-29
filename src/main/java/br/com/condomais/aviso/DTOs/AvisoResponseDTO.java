package br.com.condomais.aviso.DTOs;

import java.time.LocalDate;

import br.com.condomais.morador.DTOs.MoradorInfoDTO;
import lombok.Data;

@Data
public class AvisoResponseDTO {

    private Long id;
    private String titulo;
    private String corpo;
    private LocalDate dataPublicacao;
    private MoradorInfoDTO autor;
}