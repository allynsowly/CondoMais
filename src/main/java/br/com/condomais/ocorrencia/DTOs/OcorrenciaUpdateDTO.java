package br.com.condomais.ocorrencia.DTOs;

import br.com.condomais.ocorrencia.enums.OcorrenciaStatusEnum;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OcorrenciaUpdateDTO {

    @Size(min = 1, max = 100)
    private String titulo;

    @Size(min = 1, max = 1000)
    private String descricao;

    @Size(min = 1, max = 40)
    private String categoria;

    @Size(min = 1, max = 100)
    private String local;

    private Long apartamentoId;

    // somente síndico
    private Long responsavelId;
    private OcorrenciaStatusEnum status;
}