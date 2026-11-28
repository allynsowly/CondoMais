package br.com.condomais.aviso.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AvisoCreateDTO {

    @NotBlank
    @Size(max = 40)
    private String titulo;

    @NotBlank
    @Size(max = 500)
    private String corpo;

    // autor vem do token; dataPublicacao é definida no service
}