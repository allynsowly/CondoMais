
import { useState } from "react";
import "./NovoMoradorModal.css";

function NovoMoradorModal({ onClose, onCadastrar }) {
  const [formulario, setFormulario] = useState({
    nome: "",
    email: "",
    telefone: "",
    senha: "",
  });

  const [erro, setErro] = useState("");
  const [enviando, setEnviando] = useState(false);

  function alterarCampo(event) {
    const { name, value } = event.target;

    setFormulario((formularioAtual) => ({
      ...formularioAtual,
      [name]: value,
    }));

    setErro("");
  }

  async function enviarFormulario(event) {
    event.preventDefault();

    if (
      !formulario.nome.trim() ||
      !formulario.email.trim() ||
      !formulario.telefone.trim() ||
      !formulario.senha
    ) {
      setErro("Preencha todos os campos.");
      return;
    }

    if (formulario.senha.length < 8) {
      setErro("A senha deve ter pelo menos 8 caracteres.");
      return;
    }

    const novoMorador = {
      nome: formulario.nome.trim(),
      email: formulario.email.trim(),
      telefone: formulario.telefone.trim(),
      senha: formulario.senha,
      funcao: "COMUM",
    };

    try {
      setEnviando(true);

      await onCadastrar(novoMorador);

      onClose();
    } catch (error) {
      setErro(error.message || "Não foi possível cadastrar o morador.");
    } finally {
      setEnviando(false);
    }
  }

  return (
    <div
      className="modal-overlay"
      onMouseDown={(event) => {
        if (event.target === event.currentTarget && !enviando) {
          onClose();
        }
      }}
    >
      <div
        className="novo-morador-modal"
        onMouseDown={(event) => event.stopPropagation()}
      >
        <div className="modal-header">
          <div className="modal-title">
            <div className="modal-icon">👤</div>

            <div>
              <h2>Novo Morador</h2>
              <p>Cadastre o acesso inicial do morador.</p>
            </div>
          </div>

          <button
            type="button"
            className="close-modal"
            onClick={onClose}
            disabled={enviando}
          >
            ×
          </button>
        </div>

        <form onSubmit={enviarFormulario}>
          <div className="modal-body">
            <div className="form-group">
              <label>
                Nome completo <span>*</span>
              </label>

              <input
                type="text"
                name="nome"
                value={formulario.nome}
                onChange={alterarCampo}
                placeholder="Digite o nome completo"
                required
              />
            </div>

            <div className="form-group">
              <label>
                E-mail <span>*</span>
              </label>

              <input
                type="email"
                name="email"
                value={formulario.email}
                onChange={alterarCampo}
                placeholder="exemplo@email.com"
                required
              />
            </div>

            <div className="form-group">
              <label>
                Telefone <span>*</span>
              </label>

              <input
                type="tel"
                name="telefone"
                value={formulario.telefone}
                onChange={alterarCampo}
                placeholder="(79) 99999-9999"
                required
              />
            </div>

            <div className="form-group">
              <label>
                Senha inicial <span>*</span>
              </label>

              <input
                type="password"
                name="senha"
                value={formulario.senha}
                onChange={alterarCampo}
                placeholder="Mínimo de 8 caracteres"
                minLength={8}
                required
              />
            </div>

            {erro && (
              <small className="error-message">
                {erro}
              </small>
            )}

            <p className="required-message">
              * Campos obrigatórios
            </p>
          </div>

          <div className="modal-footer">
            <button
              type="button"
              className="cancel-button"
              onClick={onClose}
              disabled={enviando}
            >
              Cancelar
            </button>

            <button
              type="submit"
              className="submit-button"
              disabled={enviando}
            >
              {enviando ? "Cadastrando..." : "Cadastrar Morador"}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}

export default NovoMoradorModal;
