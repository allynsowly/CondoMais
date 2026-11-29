package br.com.condomais.ocorrencia.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OcorrenciaCreateDTO {

    @NotBlank
    @Size(max = 100)
    private String titulo;

    @NotBlank
    @Size(max = 1000)
    private String descricao;

    @NotBlank
    @Size(max = 40)
    private String categoria;

    @Size(max = 100)
    private String local;

    // opcional: só quando a ocorrência é de uma unidade específica
    private Long apartamentoId;

    // morador vem do token; protocolo, data e status são definidos no service
}