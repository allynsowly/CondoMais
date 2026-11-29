package br.com.condomais.compartilhado.autorizacao;

import br.com.condomais.compartilhado.excecao.ProibidoException;
import br.com.condomais.morador.enums.FuncaoMoradorEnum;
import br.com.condomais.morador.model.Morador;
import org.springframework.stereotype.Component;

@Component
public class AutorizacaoService {

    public boolean ehSindico(Morador morador) {
        return morador.getFuncao() == FuncaoMoradorEnum.SINDICO;
    }

    public void exigirSindico(Morador autenticado) {
        if (!ehSindico(autenticado)) {
            throw new ProibidoException("Apenas o síndico pode executar esse comando.");
        }
    }

    public void exigirDonoOuSindico(Morador autenticado, Long donoId) {
        boolean dono = donoId != null && donoId.equals(autenticado.getId());
        if (!dono && !ehSindico(autenticado)) {
            throw new ProibidoException("Você só pode alterar ou excluir recursos que pertencem a você.");
        }
    }
}