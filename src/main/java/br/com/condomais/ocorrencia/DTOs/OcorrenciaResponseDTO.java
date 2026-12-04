package br.com.condomais.ocorrencia.DTOs;

import java.time.LocalDateTime;

import br.com.condomais.apartamento.DTOs.ApartamentoInfoDTO;
import br.com.condomais.morador.DTOs.MoradorInfoDTO;
import br.com.condomais.ocorrencia.enums.OcorrenciaStatusEnum;
import lombok.Data;

@Data
public class OcorrenciaResponseDTO {

    private Long id;
    private String protocolo;
    private String titulo;
    private String descricao;
    private String categoria;
    private String local;
    private LocalDateTime dataRegistro;
    private OcorrenciaStatusEnum status;
    private ApartamentoInfoDTO apartamento;
    private MoradorInfoDTO morador;
    private MoradorInfoDTO responsavel;
}