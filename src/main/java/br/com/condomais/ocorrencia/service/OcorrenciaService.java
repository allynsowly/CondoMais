package br.com.condomais.ocorrencia.service;

import br.com.condomais.apartamento.model.Apartamento;
import br.com.condomais.apartamento.repository.ApartamentoRepository;
import br.com.condomais.compartilhado.autorizacao.AutorizacaoService;
import br.com.condomais.compartilhado.excecao.IdNaoEncontradoException;
import br.com.condomais.compartilhado.excecao.RequisicaoInvalidaException;
import br.com.condomais.morador.model.Morador;
import br.com.condomais.morador.repository.MoradorRepository;
import br.com.condomais.ocorrencia.DTOs.OcorrenciaCreateDTO;
import br.com.condomais.ocorrencia.DTOs.OcorrenciaResponseDTO;
import br.com.condomais.ocorrencia.DTOs.OcorrenciaInfoDTO;
import br.com.condomais.ocorrencia.DTOs.OcorrenciaUpdateDTO;
import br.com.condomais.ocorrencia.enums.OcorrenciaStatusEnum;
import br.com.condomais.ocorrencia.mapper.OcorrenciaMapper;
import br.com.condomais.ocorrencia.model.Ocorrencia;
import br.com.condomais.ocorrencia.repository.OcorrenciaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class OcorrenciaService {

    private static final String ALFABETO = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    private final OcorrenciaRepository repository;
    private final OcorrenciaMapper mapper;
    private final ApartamentoRepository apartamentoRepository;
    private final MoradorRepository moradorRepository;
    private final AutorizacaoService autorizacao;

    // síndico vê todas; morador comum vê só as próprias
    @Transactional(readOnly = true)
    public List<OcorrenciaResponseDTO> listarTudo(Morador moradorAutenticado) {
        log.debug("Listando ocorrências");
        List<Ocorrencia> ocorrencias = autorizacao.ehSindico(moradorAutenticado)
                ? repository.findAllByOrderByDataRegistroDesc()
                : repository.findByMoradorIdOrderByDataRegistroDesc(moradorAutenticado.getId());

        return ocorrencias.stream().map(mapper::toResponseDto).toList();
    }

    @Transactional(readOnly = true)
    public OcorrenciaResponseDTO buscarPorId(Long id, Morador moradorAutenticado) {
        log.debug("Buscando ocorrência de ID {}", id);
        Ocorrencia ocorrencia = buscarEntidadePorId(id);
        exigirDonoOuSindico(ocorrencia, moradorAutenticado);
        return mapper.toResponseDto(ocorrencia);
    }

    @Transactional(readOnly = true)
    public OcorrenciaInfoDTO resumo(Morador moradorAutenticado) {
        return new OcorrenciaInfoDTO(
                contar(moradorAutenticado, OcorrenciaStatusEnum.ABERTA),
                contar(moradorAutenticado, OcorrenciaStatusEnum.EM_ANDAMENTO),
                contar(moradorAutenticado, OcorrenciaStatusEnum.RESOLVIDA));
    }

    @Transactional
    public OcorrenciaResponseDTO criar(OcorrenciaCreateDTO dto, Morador moradorAutenticado) {
        Ocorrencia ocorrencia = mapper.toEntity(dto);
        ocorrencia.setProtocolo(gerarProtocolo());
        ocorrencia.setDataRegistro(LocalDateTime.now());
        ocorrencia.setStatus(OcorrenciaStatusEnum.ABERTA);
        ocorrencia.setMorador(moradorRepository.getReferenceById(moradorAutenticado.getId()));

        if (dto.getApartamentoId() != null) {
            ocorrencia.setApartamento(buscarApartamento(dto.getApartamentoId()));
        }

        Ocorrencia salva = repository.save(ocorrencia);
        log.info("Ocorrência criada com ID {} e protocolo {}", salva.getId(), salva.getProtocolo());
        return mapper.toResponseDto(salva);
    }

    @Transactional
    public OcorrenciaResponseDTO atualizar(Long id, OcorrenciaUpdateDTO dto, Morador moradorAutenticado) {
        Ocorrencia ocorrencia = buscarEntidadePorId(id);
        exigirDonoOuSindico(ocorrencia, moradorAutenticado);

        // status e responsável são do síndico
        if (dto.getStatus() != null || dto.getResponsavelId() != null) {
            autorizacao.exigirSindico(moradorAutenticado);
        }
        if (dto.getStatus() == OcorrenciaStatusEnum.ABERTA) {
            throw new RequisicaoInvalidaException(
                    "O status só pode ser alterado para EM_ANDAMENTO ou RESOLVIDA.");
        }

        mapper.updateEntityFromDto(dto, ocorrencia);

        if (dto.getApartamentoId() != null) {
            ocorrencia.setApartamento(buscarApartamento(dto.getApartamentoId()));
        }
        if (dto.getResponsavelId() != null) {
            ocorrencia.setResponsavel(buscarMorador(dto.getResponsavelId()));
        }
        if (dto.getStatus() != null) {
            ocorrencia.setStatus(dto.getStatus());
        }

        log.info("Ocorrência de ID {} atualizada", id);
        return mapper.toResponseDto(ocorrencia);
    }

    @Transactional
    public void deletar(Long id, Morador moradorAutenticado) {
        Ocorrencia ocorrencia = buscarEntidadePorId(id);
        exigirDonoOuSindico(ocorrencia, moradorAutenticado);

        repository.delete(ocorrencia);
        log.info("Ocorrência de ID {} deletada", id);
    }

    private long contar(Morador moradorAutenticado, OcorrenciaStatusEnum status) {
        return autorizacao.ehSindico(moradorAutenticado)
                ? repository.countByStatus(status)
                : repository.countByMoradorIdAndStatus(moradorAutenticado.getId(), status);
    }

    private void exigirDonoOuSindico(Ocorrencia ocorrencia, Morador moradorAutenticado) {
        Long donoId = ocorrencia.getMorador() != null ? ocorrencia.getMorador().getId() : null;
        autorizacao.exigirDonoOuSindico(moradorAutenticado, donoId);
    }

    private String gerarProtocolo() {
        for (int tentativa = 0; tentativa < 5; tentativa++) {
            String protocolo = "OC-" + Year.now().getValue() + "-" + codigoAleatorio(6);
            if (!repository.existsByProtocolo(protocolo)) {
                return protocolo;
            }
        }
        throw new IllegalStateException("Não foi possível gerar um protocolo único para a ocorrência.");
    }

    private String codigoAleatorio(int tamanho) {
        StringBuilder codigo = new StringBuilder(tamanho);
        for (int i = 0; i < tamanho; i++) {
            codigo.append(ALFABETO.charAt(RANDOM.nextInt(ALFABETO.length())));
        }
        return codigo.toString();
    }

    private Apartamento buscarApartamento(Long id) {
        return apartamentoRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Não foi encontrado apartamento de ID {}", id);
                    return new IdNaoEncontradoException(
                            "Apartamento de ID " + id + " não foi encontrado");
                });
    }

    private Morador buscarMorador(Long id) {
        return moradorRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Não foi encontrado morador de ID {}", id);
                    return new IdNaoEncontradoException(
                            "Morador de ID " + id + " não foi encontrado");
                });
    }

    private Ocorrencia buscarEntidadePorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Não foi encontrada ocorrência de ID {}", id);
                    return new IdNaoEncontradoException(
                            "Ocorrência de ID " + id + " não foi encontrada");
                });
    }
}