package br.com.condomais.reserva.repository;

import br.com.condomais.reserva.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // Conflito de horário (criar e atualizar reserva)
    @Query("""
        select count(r) > 0 from Reserva r
        where r.areaComum.id = :areaComumId
          and r.data = :data
          and r.status <> br.com.condomais.reserva.enums.ReservaStatusEnum.CANCELADA
          and r.horarioInicio < :fim
          and r.horarioFim > :inicio
          and (:ignorarId is null or r.id <> :ignorarId)
        """)
    boolean existeConflito(@Param("areaComumId") Long areaComumId,
                           @Param("data") LocalDate data,
                           @Param("inicio") LocalTime inicio,
                           @Param("fim") LocalTime fim,
                           @Param("ignorarId") Long ignorarId);

    // Exclusão de morador: cancela as reservas que ainda não terminaram
    @Modifying
    @Query("""
        update Reserva r
        set r.status = br.com.condomais.reserva.enums.ReservaStatusEnum.CANCELADA
        where r.morador.id = :moradorId
          and r.status = br.com.condomais.reserva.enums.ReservaStatusEnum.MARCADA
          and (r.data > :hoje or (r.data = :hoje and r.horarioFim > :agora))
        """)
    int cancelarNaoRealizadasDoMorador(@Param("moradorId") Long moradorId,
                                       @Param("hoje") LocalDate hoje,
                                       @Param("agora") LocalTime agora);

    // Exclusão de morador: mantém as reservas, sem dono
    @Modifying
    @Query("update Reserva r set r.morador = null where r.morador.id = :moradorId")
    int desvincularMorador(@Param("moradorId") Long moradorId);
}