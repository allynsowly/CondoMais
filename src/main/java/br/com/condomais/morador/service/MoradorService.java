package br.com.condomais.morador.service;

import br.com.condomais.apartamento.model.Apartamento;
import br.com.condomais.apartamento.repository.ApartamentoRepository;
import br.com.condomais.compartilhado.autorizacao.AutorizacaoService;
import br.com.condomais.compartilhado.excecao.EmailJaExisteException;
import br.com.condomais.compartilhado.excecao.IdNaoEncontradoException;
import br.com.condomais.compartilhado.excecao.ProibidoException;
import br.com.condomais.login.auth.DTOs.AlterarSenhaRequestDTO;
import br.com.condomais.login.auth.services.RefreshTokenService;
import br.com.condomais.morador.DTOs.MoradorCreateDTO;
import br.com.condomais.morador.DTOs.MoradorResponseDTO;
import br.com.condomais.morador.DTOs.MoradorUpdateDTO;
import br.com.condomais.morador.mapper.MoradorMapper;
import br.com.condomais.morador.model.Morador;
import br.com.condomais.morador.repository.MoradorRepository;
import br.com.condomais.ocorrencia.repository.OcorrenciaRepository;
import br.com.condomais.reserva.repository.ReservaRepository;
import br.com.condomais.aviso.repository.AvisoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class MoradorService {

    private final MoradorRepository repository;
    private final MoradorMapper mapper;
    private final ApartamentoRepository apartamentoRepository;
    private final PasswordEncoder passwordEncoder;
    private final RefreshTokenService refreshTokenService;
    private final AutorizacaoService autorizacao;
    private final ReservaRepository reservaRepository;
    private final AvisoRepository avisoRepository;
    private final OcorrenciaRepository ocorrenciaRepository;

    @Transactional(readOnly = true)
    public List<MoradorResponseDTO> listarTudo(Morador moradorAutenticado) {
        autorizacao.exigirSindico(moradorAutenticado);
        log.debug("Listando todos os moradores");
        return repository
                    .findAll()
                    .stream()
                    .map(mapper::toResponseDto)
                    .toList();
    }

    @Transactional(readOnly = true)
    public MoradorResponseDTO buscarPorId(Long id) {
        log.debug("Buscando morador de ID {}", id);
        return mapper.toResponseDto(buscarEntidadePorId(id));
    }

    @Transactional(readOnly = true)
    public MoradorResponseDTO buscarPorIdComoSindico(Long id, Morador moradorAutenticado) {
        autorizacao.exigirSindico(moradorAutenticado);
        return mapper.toResponseDto(buscarEntidadePorId(id));
    }

    // Chamado pelo AuthService.cadastrar (sem controller próprio)
    @Transactional
    public MoradorResponseDTO criar(MoradorCreateDTO dto) {
        Morador morador = mapper.toEntity(dto);
        if (dto.getApartamentoId() != null) {
            morador.setApartamento(buscarApartamento(dto.getApartamentoId()));
        }

        Morador salvo = repository.save(morador);
        log.info("Morador criado com ID {}", salvo.getId());
        return mapper.toResponseDto(salvo);
    }

    @Transactional
    public MoradorResponseDTO atualizar(Long id, MoradorUpdateDTO dto, Morador moradorAutenticado) {
        autorizacao.exigirDonoOuSindico(moradorAutenticado, id);
        return aplicarAtualizacao(buscarEntidadePorId(id), dto);
    }

    @Transactional
    public MoradorResponseDTO atualizarEu(Morador moradorAutenticado, MoradorUpdateDTO request) {
        return aplicarAtualizacao(buscarEntidadePorId(moradorAutenticado.getId()), request);
    }

    @Transactional
    public void alterarSenha(Long moradorId, AlterarSenhaRequestDTO request) {
        Morador morador = buscarEntidadePorId(moradorId);

        if (!passwordEncoder.matches(request.getSenhaAtual(), morador.getSenha())) {
            throw new ProibidoException("Senha atual incorreta.");
        }

        morador.setSenha(passwordEncoder.encode(request.getNovaSenha()));
        refreshTokenService.revogarTodos(moradorId);
    }

    @Transactional
    public void deletar(Long id, Morador moradorAutenticado) {
        autorizacao.exigirDonoOuSindico(moradorAutenticado, id);

        Morador morador = buscarEntidadePorId(id);

        LocalDateTime agora = LocalDateTime.now();
        reservaRepository.cancelarNaoRealizadasDoMorador(id, agora.toLocalDate(), agora.toLocalTime());
        reservaRepository.desvincularMorador(id);
        avisoRepository.desvincularAutor(id);
        ocorrenciaRepository.desvincularMorador(id);
        ocorrenciaRepository.desvincularResponsavel(id);
        refreshTokenService.excluirTodos(id);

        repository.delete(morador);
        log.info("Morador de ID {} deletado", id);
    }

    private MoradorResponseDTO aplicarAtualizacao(Morador morador, MoradorUpdateDTO dto) {
        if (dto.getEmail() != null
                && !dto.getEmail().equals(morador.getEmail())
                && repository.existePorEmail(dto.getEmail())) {
            throw new EmailJaExisteException(dto.getEmail());
        }

        mapper.updateEntityFromDto(dto, morador);
        if (dto.getApartamentoId() != null) {
            morador.setApartamento(buscarApartamento(dto.getApartamentoId()));
        }

        log.info("Morador de ID {} atualizado", morador.getId());
        return mapper.toResponseDto(morador);
    }

    private Apartamento buscarApartamento(Long id) {
        return apartamentoRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Não foi encontrado apartamento de ID {}", id);
                    return new IdNaoEncontradoException(
                            "Apartamento de ID " + id + " não foi encontrado");
                });
    }

    private Morador buscarEntidadePorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Não foi encontrado morador de ID {}", id);
                    return new IdNaoEncontradoException(
                            "Morador de ID " + id + " não foi encontrado");
                });
    }

    public Optional<Morador> acharPorEmail(String email) {
        return repository.acharPorEmail(email);
    }

    public Boolean existePorEmail(String email) {
        return repository.existePorEmail(email);
    }
}