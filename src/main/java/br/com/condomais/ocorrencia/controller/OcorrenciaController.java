package br.com.condomais.ocorrencia.controller;

import br.com.condomais.login.security.details.MoradorDetailsImpl;
import br.com.condomais.ocorrencia.DTOs.OcorrenciaCreateDTO;
import br.com.condomais.ocorrencia.DTOs.OcorrenciaResponseDTO;
import br.com.condomais.ocorrencia.DTOs.OcorrenciaInfoDTO;
import br.com.condomais.ocorrencia.DTOs.OcorrenciaUpdateDTO;
import br.com.condomais.ocorrencia.service.OcorrenciaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ocorrencias")
@RequiredArgsConstructor
public class OcorrenciaController {

    private final OcorrenciaService service;

    @GetMapping
    public ResponseEntity<List<OcorrenciaResponseDTO>> listarTudo(
            @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.ok(service.listarTudo(moradorDetails.getMorador()));
    }

    @GetMapping("/resumo")
    public ResponseEntity<OcorrenciaInfoDTO> resumo(
            @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.ok(service.resumo(moradorDetails.getMorador()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OcorrenciaResponseDTO> buscarPorId(
            @PathVariable Long id,
            @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.ok(service.buscarPorId(id, moradorDetails.getMorador()));
    }

    @PostMapping
    public ResponseEntity<OcorrenciaResponseDTO> criar(
            @RequestBody @Valid OcorrenciaCreateDTO dto,
            @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto, moradorDetails.getMorador()));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<OcorrenciaResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid OcorrenciaUpdateDTO dto,
            @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.ok(service.atualizar(id, dto, moradorDetails.getMorador()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id,
            @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        service.deletar(id, moradorDetails.getMorador());
        return ResponseEntity.noContent().build();
    }
}