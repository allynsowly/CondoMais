package br.com.condomais.areacomum.controller;

import br.com.condomais.areacomum.DTOs.AreaComumCreateDTO;
import br.com.condomais.areacomum.DTOs.AreaComumResponseDTO;
import br.com.condomais.areacomum.DTOs.AreaComumUpdateDTO;
import br.com.condomais.areacomum.service.AreaComumService;
import br.com.condomais.login.security.details.MoradorDetailsImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/area-comum")
@RequiredArgsConstructor
public class AreaComumController {

    private final AreaComumService service;

    @GetMapping
    public ResponseEntity<List<AreaComumResponseDTO>> listarTudo() {
        return ResponseEntity.status(HttpStatus.OK).body(service.listarTudo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AreaComumResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<AreaComumResponseDTO> criar(@RequestBody @Valid AreaComumCreateDTO dto,
                                                    @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto, moradorDetails.getMorador()));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AreaComumResponseDTO> atualizar(@PathVariable Long id,
                                                        @RequestBody @Valid AreaComumUpdateDTO dto,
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
