package br.com.condomais.aviso.DTOs;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AvisoUpdateDTO {

    @Size(min = 1, max = 40)
    private String titulo;

    @Size(min = 1, max = 500)
    private String corpo;
}