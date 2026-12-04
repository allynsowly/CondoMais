package br.com.condomais.aviso.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.condomais.aviso.model.Aviso;

public interface AvisoRepository extends JpaRepository<Aviso, Long> {
    @Modifying
    @Query("update Aviso a set a.autor = null where a.autor.id = :moradorId")
    int desvincularAutor(@Param("moradorId") Long moradorId);
}
