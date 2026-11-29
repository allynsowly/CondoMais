package br.com.condomais.login.auth.refreshToken;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    
    @EntityGraph(attributePaths = "morador")
    Optional<RefreshToken> findByTokenHash(String tokenHash);

    @Modifying
    @Query("update RefreshToken r set r.revogado =  true where r.morador.id = :id and r.revogado = false")
    int revogarTodosDoMorador(@Param("id") Long id);

    @Modifying
    @Query("delete from RefreshToken t where t.morador.id = :moradorId")
    int excluirTodosDoMorador(@Param("moradorId") Long moradorId);

}
