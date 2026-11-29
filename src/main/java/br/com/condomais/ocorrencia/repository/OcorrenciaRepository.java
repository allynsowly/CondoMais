package br.com.condomais.ocorrencia.repository;

import br.com.condomais.ocorrencia.enums.OcorrenciaStatusEnum;
import br.com.condomais.ocorrencia.model.Ocorrencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Long> {

    List<Ocorrencia> findAllByOrderByDataRegistroDesc();

    List<Ocorrencia> findByMoradorIdOrderByDataRegistroDesc(Long moradorId);

    boolean existsByProtocolo(String protocolo);

    long countByStatus(OcorrenciaStatusEnum status);

    long countByMoradorIdAndStatus(Long moradorId, OcorrenciaStatusEnum status);

    // Exclusão de morador: as ocorrências são mantidas, sem vínculo
    @Modifying
    @Query("update Ocorrencia o set o.morador = null where o.morador.id = :moradorId")
    int desvincularMorador(@Param("moradorId") Long moradorId);

    @Modifying
    @Query("update Ocorrencia o set o.responsavel = null where o.responsavel.id = :moradorId")
    int desvincularResponsavel(@Param("moradorId") Long moradorId);

    // Exclusão de apartamento: as ocorrências são mantidas, sem unidade
    @Modifying
    @Query("update Ocorrencia o set o.apartamento = null where o.apartamento.id = :apartamentoId")
    int desvincularApartamento(@Param("apartamentoId") Long apartamentoId);
}