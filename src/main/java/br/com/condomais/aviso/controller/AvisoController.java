package br.com.condomais.aviso.controller;

import br.com.condomais.aviso.DTOs.AvisoCreateDTO;
import br.com.condomais.aviso.DTOs.AvisoResponseDTO;
import br.com.condomais.aviso.DTOs.AvisoUpdateDTO;
import br.com.condomais.aviso.service.AvisoService;
import br.com.condomais.login.security.details.MoradorDetailsImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/avisos")
@RequiredArgsConstructor
public class AvisoController {

    private final AvisoService service;

    @GetMapping
    public ResponseEntity<List<AvisoResponseDTO>> listarTudo() {
        return ResponseEntity.status(HttpStatus.OK).body(service.listarTudo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AvisoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<AvisoResponseDTO> criar(@RequestBody @Valid AvisoCreateDTO dto,
                                                @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto, moradorDetails.getMorador()));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AvisoResponseDTO> atualizar(@PathVariable Long id,
                                                    @RequestBody @Valid AvisoUpdateDTO dto,
                                                    @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.ok(service.atualizar(id, dto, moradorDetails.getMorador()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id,
                                        @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        service.deletar(id, moradorDetails.getMorador());
        return ResponseEntity.noContent().build();
    }
}
