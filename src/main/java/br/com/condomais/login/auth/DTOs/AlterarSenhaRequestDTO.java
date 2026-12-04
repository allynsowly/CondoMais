package br.com.condomais.login.auth.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter 
public class AlterarSenhaRequestDTO {
    @NotBlank
    private String senhaAtual;

    @NotBlank
    @Size(min = 8, max = 72)
    private String novaSenha;
}
