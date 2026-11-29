
import { useState } from "react";
import Header from "../../components/Header";
import Sidebar from "../../components/Sidebar";
import "./Configuracoes.css";

function Configuracoes({ onSair, onNavigate, paginaAtual }) {
  const [condominio, setCondominio] = useState({
    nome: "",
    cnpj: "",
    endereco: "",
    telefone: "",
    email: ""
  });

  const [sindico, setSindico] = useState({
    nome: "Carlos Silva",
    email: "",
    telefone: ""
  });

  const [preferencias, setPreferencias] = useState({
    avisos: true,
    reservas: true,
    ocorrencias: true,
    email: false
  });

  const [senha, setSenha] = useState({
    atual: "",
    nova: "",
    confirmar: ""
  });

  function atualizarCondominio(evento) {
    const { name, value } = evento.target;
    setCondominio({ ...condominio, [name]: value });
  }

  function atualizarSindico(evento) {
    const { name, value } = evento.target;
    setSindico({ ...sindico, [name]: value });
  }

  function alterarPreferencia(nome) {
    setPreferencias({
      ...preferencias,
      [nome]: !preferencias[nome]
    });
  }

  function salvarCondominio(evento) {
    evento.preventDefault();
    alert("Dados do condomínio atualizados nesta sessão!");
  }

  function salvarSindico(evento) {
    evento.preventDefault();
    alert("Dados do síndico atualizados nesta sessão!");
  }

  function salvarPreferencias(evento) {
    evento.preventDefault();
    alert("Preferências atualizadas nesta sessão!");
  }

  function alterarSenha(evento) {
    evento.preventDefault();

    if (!senha.atual || !senha.nova || !senha.confirmar) {
      alert("Preencha todos os campos de senha.");
      return;
    }

    if (senha.nova.length < 8) {
      alert("A nova senha deve possuir pelo menos 8 caracteres.");
      return;
    }

    if (senha.nova !== senha.confirmar) {
      alert("A nova senha e a confirmação não são iguais.");
      return;
    }

    alert("Validação concluída! A alteração real dependerá da integração com o backend.");

    setSenha({ atual: "", nova: "", confirmar: "" });
  }

  return (
    <div className="configuracoes-page">
      <Sidebar
        tipo="sindico"
        onSair={onSair}
        onNavigate={onNavigate}
        paginaAtual={paginaAtual}
      />

      <div className="configuracoes-main">
        <Header nome="Carlos Silva" cargo="Síndico" />

        <main className="configuracoes-content">
          <div className="configuracoes-heading">
            <div>
              <h1>⚙️ Configurações</h1>
              <p>Gerencie as informações e preferências do condomínio.</p>
            </div>
          </div>

          {/* DADOS DO CONDOMÍNIO */}
          <section className="config-card">
            <div className="config-card-header">
              <div className="config-icon">🏢</div>
              <div>
                <h2>Dados do condomínio</h2>
                <p>Informações gerais do condomínio.</p>
              </div>
            </div>

            <form onSubmit={salvarCondominio}>
              <div className="config-form-grid">
                <label>
                  Nome do condomínio
                  <input
                    name="nome"
                    value={condominio.nome}
                    onChange={atualizarCondominio}
                    placeholder="Digite o nome do condomínio"
                  />
                </label>

                <label>
                  CNPJ
                  <input
                    name="cnpj"
                    value={condominio.cnpj}
                    onChange={atualizarCondominio}
                    placeholder="00.000.000/0000-00"
                  />
                </label>

                <label className="config-full-width">
                  Endereço
                  <input
                    name="endereco"
                    value={condominio.endereco}
                    onChange={atualizarCondominio}
                    placeholder="Digite o endereço completo"
                  />
                </label>

                <label>
                  Telefone
                  <input
                    name="telefone"
                    value={condominio.telefone}
                    onChange={atualizarCondominio}
                    placeholder="(00) 00000-0000"
                  />
                </label>

                <label>
                  E-mail
                  <input
                    type="email"
                    name="email"
                    value={condominio.email}
                    onChange={atualizarCondominio}
                    placeholder="contato@condominio.com"
                  />
                </label>
              </div>

              <button className="config-save-button" type="submit">
                Salvar dados
              </button>
            </form>
          </section>

          {/* DADOS DO SÍNDICO */}
          <section className="config-card">
            <div className="config-card-header">
              <div className="config-icon">👤</div>
              <div>
                <h2>Dados do síndico</h2>
                <p>Informações de contato do responsável.</p>
              </div>
            </div>

            <form onSubmit={salvarSindico}>
              <div className="config-form-grid">
                <label>
                  Nome completo
                  <input
                    name="nome"
                    value={sindico.nome}
                    onChange={atualizarSindico}
                    required
                  />
                </label>

                <label>
                  E-mail
                  <input
                    type="email"
                    name="email"
                    value={sindico.email}
                    onChange={atualizarSindico}
                    placeholder="Digite seu e-mail"
                  />
                </label>

                <label>
                  Telefone
                  <input
                    name="telefone"
                    value={sindico.telefone}
                    onChange={atualizarSindico}
                    placeholder="(00) 00000-0000"
                  />
                </label>

                <label>
                  Cargo
                  <input value="Síndico" disabled />
                </label>
              </div>

              <button className="config-save-button" type="submit">
                Salvar dados
              </button>
            </form>
          </section>

          {/* PREFERÊNCIAS DO SISTEMA */}
          <section className="config-card">
            <div className="config-card-header">
              <div className="config-icon">🔔</div>
              <div>
                <h2>Preferências do sistema</h2>
                <p>Escolha quais notificações deseja receber.</p>
              </div>
            </div>

            <form onSubmit={salvarPreferencias}>
              <div className="config-preferences">
                <div className="config-preference-item">
                  <div>
                    <strong>Avisos do condomínio</strong>
                    <p>Receber notificações sobre novos avisos.</p>
                  </div>
                  <input
                    type="checkbox"
                    checked={preferencias.avisos}
                    onChange={() => alterarPreferencia("avisos")}
                  />
                </div>

                <div className="config-preference-item">
                  <div>
                    <strong>Reservas</strong>
                    <p>Receber notificações sobre reservas de espaços.</p>
                  </div>
                  <input
                    type="checkbox"
                    checked={preferencias.reservas}
                    onChange={() => alterarPreferencia("reservas")}
                  />
                </div>

                <div className="config-preference-item">
                  <div>
                    <strong>Ocorrências</strong>
                    <p>Receber notificações sobre novas ocorrências.</p>
                  </div>
                  <input
                    type="checkbox"
                    checked={preferencias.ocorrencias}
                    onChange={() => alterarPreferencia("ocorrencias")}
                  />
                </div>

                <div className="config-preference-item">
                  <div>
                    <strong>Notificações por e-mail</strong>
                    <p>Receber comunicados no endereço cadastrado.</p>
                  </div>
                  <input
                    type="checkbox"
                    checked={preferencias.email}
                    onChange={() => alterarPreferencia("email")}
                  />
                </div>
              </div>

              <button className="config-save-button" type="submit">
                Salvar preferências
              </button>
            </form>
          </section>

          {/* SEGURANÇA */}
          <section className="config-card">
            <div className="config-card-header">
              <div className="config-icon">🔒</div>
              <div>
                <h2>Segurança</h2>
                <p>Gerencie sua senha de acesso.</p>
              </div>
            </div>

            <form onSubmit={alterarSenha}>
              <div className="config-form-grid">
                <label className="config-full-width">
                  Senha atual
                  <input
                    type="password"
                    value={senha.atual}
                    onChange={(e) =>
                      setSenha({ ...senha, atual: e.target.value })
                    }
                    placeholder="Digite sua senha atual"
                  />
                </label>

                <label>
                  Nova senha
                  <input
                    type="password"
                    value={senha.nova}
                    onChange={(e) =>
                      setSenha({ ...senha, nova: e.target.value })
                    }
                    placeholder="Mínimo de 8 caracteres"
                  />
                </label>

                <label>
                  Confirmar nova senha
                  <input
                    type="password"
                    value={senha.confirmar}
                    onChange={(e) =>
                      setSenha({ ...senha, confirmar: e.target.value })
                    }
                    placeholder="Repita a nova senha"
                  />
                </label>
              </div>

              <button className="config-save-button" type="submit">
                Alterar senha
              </button>
            </form>
          </section>
        </main>
      </div>
    </div>
  );
}

export default Configuracoes;
