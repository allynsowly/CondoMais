package br.com.condomais.areacomum.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import br.com.condomais.areacomum.model.AreaComum;

import jakarta.persistence.LockModeType;

import java.util.Optional;

public interface AreaComumRepository extends JpaRepository<AreaComum, Long>{
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select a from AreaComum a where a.id = :id")
    Optional<AreaComum> buscarTravadaPorId(@Param("id") Long id);
}