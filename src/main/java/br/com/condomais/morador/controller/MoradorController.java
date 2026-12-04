package br.com.condomais.morador.controller;

import br.com.condomais.login.auth.DTOs.AlterarSenhaRequestDTO;
import br.com.condomais.login.security.details.MoradorDetailsImpl;
import br.com.condomais.morador.DTOs.MoradorResponseDTO;
import br.com.condomais.morador.DTOs.MoradorUpdateDTO;
import br.com.condomais.morador.service.MoradorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/moradores")
@RequiredArgsConstructor
public class MoradorController {

    private final MoradorService service;

    @GetMapping("/eu")
    public ResponseEntity<MoradorResponseDTO> getEu(@AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        Long idProcurado = moradorDetails.getMorador().getId();
        MoradorResponseDTO resposta = service.buscarPorId(idProcurado);
        return ResponseEntity.ok(resposta);
    }

    @GetMapping
    public ResponseEntity<List<MoradorResponseDTO>> listarTudo(
            @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.ok(service.listarTudo(moradorDetails.getMorador()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MoradorResponseDTO> buscarPorId(
            @PathVariable Long id,
            @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {

        MoradorResponseDTO resposta = service.buscarPorIdComoSindico(id, moradorDetails.getMorador());

        return ResponseEntity.ok(resposta);
    }

    @PatchMapping("/eu")
    public ResponseEntity<MoradorResponseDTO> atualizar(@Valid @RequestBody MoradorUpdateDTO request, @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        MoradorResponseDTO response = service.atualizarEu(moradorDetails.getMorador(), request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/eu/senha")
    public ResponseEntity<Void> alterarSenha(
        @Valid @RequestBody AlterarSenhaRequestDTO request,
        @AuthenticationPrincipal MoradorDetailsImpl moradorDetails
    ) {
        service.alterarSenha(moradorDetails.getMorador().getId(), request);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MoradorResponseDTO> atualizarMorador(
            @PathVariable Long id,
            @Valid @RequestBody MoradorUpdateDTO request,
            @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {

        MoradorResponseDTO resposta = service.atualizar(
                id,
                request,
                moradorDetails.getMorador()
        );

        return ResponseEntity.ok(resposta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarMorador(
            @PathVariable Long id,
            @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {

        service.deletar(id, moradorDetails.getMorador());

        return ResponseEntity.noContent().build();
    }
}