package br.com.condomais.reserva.controller;

import br.com.condomais.login.security.details.MoradorDetailsImpl;
import br.com.condomais.reserva.DTOs.ReservaCreateDTO;
import br.com.condomais.reserva.DTOs.ReservaResponseDTO;
import br.com.condomais.reserva.DTOs.ReservaUpdateDTO;
import br.com.condomais.reserva.service.ReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService service;

    @GetMapping
    public ResponseEntity<List<ReservaResponseDTO>> listarTudo() {
        return ResponseEntity.status(HttpStatus.OK).body(service.listarTudo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> criar(@RequestBody @Valid ReservaCreateDTO dto,
                                                    @AuthenticationPrincipal MoradorDetailsImpl moradorDetails) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto, moradorDetails.getMorador()));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> atualizar(@PathVariable Long id,
                                                        @RequestBody @Valid ReservaUpdateDTO dto,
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
