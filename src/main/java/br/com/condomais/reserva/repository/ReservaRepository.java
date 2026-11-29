package br.com.condomais.reserva.repository;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.condomais.reserva.model.Reserva;

// query de cancelamento de reservas que ainda iam acontecer 
// está presumindo o modelo novo modelo de Reserva.

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    @Modifying
    @Query("update Reserva r set r.morador = null where r.morador.id = :moradorId")
    int desvincularMorador(@Param("moradorId") Long moradorId);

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
}
