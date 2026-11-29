package br.com.condomais.morador.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MoradorUpdateDTO {

    @Size(min = 2, max = 120)
    private String nome;

    @Email
    private String email;

    private String telefone;

    private Long apartamentoId;
}