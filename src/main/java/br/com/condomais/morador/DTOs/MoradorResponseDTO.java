package br.com.condomais.morador.DTOs;

import br.com.condomais.apartamento.DTOs.ApartamentoInfoDTO;
import br.com.condomais.morador.enums.FuncaoMoradorEnum;
import lombok.Data;

@Data
public class MoradorResponseDTO {

    private Long id;
    private String nome;
    private FuncaoMoradorEnum funcao;
    private String telefone;
    private ApartamentoInfoDTO apartamento;
}