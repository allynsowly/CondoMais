package br.com.condomais.apartamento.controller;

import br.com.condomais.apartamento.DTOs.ApartamentoCreateDTO;
import br.com.condomais.apartamento.DTOs.ApartamentoResponseDTO;
import br.com.condomais.apartamento.DTOs.ApartamentoUpdateDTO;
import br.com.condomais.apartamento.service.ApartamentoService;
import br.com.condomais.login.security.details.MoradorDetailsImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/apartamentos")
@RequiredArgsConstructor
public class ApartamentoController {

    private final ApartamentoService service;

    @GetMapping
    public ResponseEntity<List<ApartamentoResponseDTO>> listarTudo(@AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.status(HttpStatus.OK).body(service.listarTudo(moradorDetails.getMorador()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApartamentoResponseDTO> buscarPorId(@PathVariable Long id, @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.status(HttpStatus.OK).body(service.buscarPorId(id, moradorDetails.getMorador()));
    }

    @PostMapping
    public ResponseEntity<ApartamentoResponseDTO> criar(@RequestBody @Valid ApartamentoCreateDTO dto,
                                                        @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto, moradorDetails.getMorador()));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApartamentoResponseDTO> atualizar(@PathVariable Long id,
                                                            @RequestBody @Valid ApartamentoUpdateDTO dto,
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