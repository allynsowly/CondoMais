package br.com.condomais.aviso.service;

import br.com.condomais.aviso.DTOs.AvisoCreateDTO;
import br.com.condomais.aviso.DTOs.AvisoResponseDTO;
import br.com.condomais.aviso.DTOs.AvisoUpdateDTO;
import br.com.condomais.aviso.mapper.AvisoMapper;
import br.com.condomais.aviso.model.Aviso;
import br.com.condomais.aviso.repository.AvisoRepository;
import br.com.condomais.compartilhado.autorizacao.AutorizacaoService;
import br.com.condomais.compartilhado.excecao.IdNaoEncontradoException;
import br.com.condomais.morador.model.Morador;
import br.com.condomais.morador.repository.MoradorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AvisoService {

    private final AvisoRepository repository;
    private final AvisoMapper mapper;
    private final MoradorRepository moradorRepository;
    private final AutorizacaoService autorizacao;

    @Transactional(readOnly = true)
    public List<AvisoResponseDTO> listarTudo() {
        log.debug("Listando todos os avisos");
        return repository.findAll()
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public AvisoResponseDTO buscarPorId(Long id) {
        log.debug("Buscando aviso de ID {}", id);
        return mapper.toResponseDto(buscarEntidadePorId(id));
    }

    @Transactional
    public AvisoResponseDTO criar(AvisoCreateDTO dto, Morador moradorAutenticado) {
        Aviso aviso = mapper.toEntity(dto);
        aviso.setAutor(moradorRepository.getReferenceById(moradorAutenticado.getId()));
        aviso.setDataPublicacao(LocalDate.now());

        Aviso salvo = repository.save(aviso);
        log.info("Aviso criado com ID {}", salvo.getId());
        return mapper.toResponseDto(salvo);
    }

    @Transactional
    public AvisoResponseDTO atualizar(Long id, AvisoUpdateDTO dto, Morador moradorAutenticado) {
        Aviso aviso = buscarEntidadePorId(id);
        exigirAutorOuSindico(aviso, moradorAutenticado);

        mapper.updateEntityFromDto(dto, aviso);
        log.info("Aviso de ID {} atualizado", id);
        return mapper.toResponseDto(aviso);
    }

    @Transactional
    public void deletar(Long id, Morador moradorAutenticado) {
        Aviso aviso = buscarEntidadePorId(id);
        exigirAutorOuSindico(aviso, moradorAutenticado);

        repository.delete(aviso);
        log.info("Aviso de ID {} deletado", id);
    }

    private void exigirAutorOuSindico(Aviso aviso, Morador moradorAutenticado) {
        Long autorId = aviso.getAutor() != null ? aviso.getAutor().getId() : null;
        autorizacao.exigirDonoOuSindico(moradorAutenticado, autorId);
    }

    private Aviso buscarEntidadePorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Não foi encontrado aviso de ID {}", id);
                    return new IdNaoEncontradoException(
                            "Aviso de ID " + id + " não foi encontrado");
                });
    }
}