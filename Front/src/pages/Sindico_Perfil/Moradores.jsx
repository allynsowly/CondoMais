import Header from "../../components/Header";
import Sidebar from "../../components/Sidebar";
import "./Moradores.css";
import NovoMoradorModal from "./NovoMoradorModal";
import { useEffect, useState } from "react";
import { listarMoradores } from "../../services/moradorService";
import NovaUnidadeModal from "./NovaUnidadeModal";


function Moradores({
  onSair,
  onNavigate,
  paginaAtual,
  cadastrarMorador,
  cadastrarUnidade
}) {
  const [moradores, setMoradores] = useState([]);
  const [erro, setErro] = useState("");
  const [carregando, setCarregando] = useState(true);

  const [modalAberto, setModalAberto] = useState(false);
  const [modalAbertoUnidades, setModalAbertoUnidades] = useState(false);

  useEffect(() => {
    async function carregarMoradores() {
      try {
        setCarregando(true);
        setErro("");

        const dados = await listarMoradores();

        console.log("Moradores recebidos da API:", dados);

        setMoradores(Array.isArray(dados) ? dados : []);
      } catch (error) {
        setErro(error.message || "Não foi possível carregar os moradores.");
      } finally {
        setCarregando(false);
      }
    }

    carregarMoradores();
  }, []);

  return (
    <div className="moradores-page">

      <Sidebar tipo="sindico"
      onSair={onSair}
      onNavigate={onNavigate}
      paginaAtual={paginaAtual} />

      <div className="moradores-main">

        <Header
          nome="Carlos Silva"
          cargo="Síndico"
        />

        <main className="moradores-content">

          {/* CABEÇALHO DA PÁGINA */}

          <section className="moradores-header">

            <div className="moradores-header-left">

              <div className="moradores-header-icon">
                👥
              </div>

              <div>
                <h1>Moradores</h1>

                <p>
                  Gerencie os moradores, unidades e seus dados de cadastro.
                </p>
              </div>

            </div>

            <button className="new-resident-button"
            onClick={() => setModalAberto(true)}>
              <span>＋</span>
              Novo Morador
            </button>

          </section>


          {/* CARDS */}

          <section className="moradores-summary">

            <div className="resident-summary-card primary">

              <div className="summary-icon">
                👥
              </div>

              <div className="summary-info">
                <span>Total de Moradores</span>
                <strong>{moradores.length}</strong>
                <small>Em todas as unidades</small>
              </div>

            </div>


            <div className="resident-summary-card green">

              <div className="summary-icon">
                🏠
              </div>

              <div className="summary-info">
                <span>Unidades Ocupadas</span>
                <strong>92</strong>
                <small>De 100 unidades</small>
              </div>

            </div>


            <div className="resident-summary-card purple">

              <div className="summary-icon">
                🚗
              </div>

              <div className="summary-info">
                <span>Veículos Cadastrados</span>
                <strong>181</strong>
                <small>Vinculados aos moradores</small>
              </div>

            </div>


            <div className="resident-summary-card orange">

              <div className="summary-icon">
                ☎
              </div>

              <div className="summary-info">
                <span>Contatos de Emergência</span>
                <strong>237</strong>
                <small>Cadastrados</small>
              </div>

            </div>

          </section>


          {/* ÁREA DA LISTA + LATERAL */}

          <section className="moradores-grid">

            {/* LISTA DE MORADORES */}

            <div className="residents-card">

              <div className="residents-card-title">
                <h2>👥 Lista de Moradores</h2>
              </div>

              {carregando && (
  <p>Carregando moradores...</p>
)}

{erro && (
  <p className="error-message">
    {erro}
  </p>
)}


              {/* FILTROS */}

              <div className="residents-filters">

                <div className="resident-search">

                  <span>⌕</span>

                  <input
                    type="text"
                    placeholder="Buscar por nome, unidade, CPF ou e-mail..."
                  />

                </div>


                <select>
                  <option>Todas as unidades</option>
                  <option>Bloco A</option>
                  <option>Bloco B</option>
                  <option>Bloco C</option>
                  <option>Bloco D</option>
                  <option>Bloco E</option>
                </select>


                <select>
                  <option>Todos os status</option>
                  <option>Ativo</option>
                  <option>Inativo</option>
                </select>


                <button className="clear-filters">
                  ⚱ Limpar filtros
                </button>

              </div>


              {/* TABELA */}

              <div className="residents-table-wrapper">

                <table className="residents-table">

                  <thead>

                    <tr>

                      <th>
                        <input type="checkbox" />
                      </th>

                      <th>Nome</th>
                      <th>Função</th>
                      <th>Unidade</th>
                      <th>Telefone</th>
                      <th>Ações</th>

                    </tr>

                  </thead>


                  <tbody>

                    
{moradores.map((morador, index) => (
  <tr key={morador.id}>
    <td>
      <input type="checkbox" />
    </td>

    <td>
      <div className="resident-name">
        <div className={`resident-avatar avatar-${index}`}>
          👤
        </div>

        <span>{morador.nome}</span>
      </div>
    </td>

    <td>
      {morador.funcao === "SINDICO"
        ? "Síndico"
        : "Morador"}
    </td>

    <td>
      {morador.apartamento
        ? "Unidade vinculada"
        : "Sem unidade"}
    </td>

    <td>
      {morador.telefone || "Não informado"}
    </td>

    <td>
      <div className="resident-actions">
        <button title="Visualizar">
          ◉
        </button>

        <button title="Editar">
          ✎
        </button>

        <button title="Mais opções">
          ⋯
        </button>
      </div>
    </td>
  </tr>
))}


                  </tbody>

                </table>

              </div>


              {/* PAGINAÇÃO */}

              <div className="residents-footer">

                <span>
                  Mostrando {moradores.length} moradores
                </span>


                <div className="pagination">

                  <button>‹</button>

                  <button className="selected">
                    1
                  </button>

                  <button>2</button>
                  <button>3</button>
                  <button>4</button>
                  <button>5</button>

                  <span>...</span>

                  <button>25</button>

                  <button>›</button>

                </div>

              </div>

            </div>


            {/* LATERAL */}

            <div className="resident-sidebar">


              {/* DETALHES */}

              <div className="resident-side-card">

                <div className="side-card-header">

                  <h2>
                    👤 Detalhes do Morador
                  </h2>

                  <a href="#">
                    Ver todos
                  </a>

                </div>


                <div className="resident-details">

                  <div className="large-avatar">
                    👩🏻
                  </div>


                  <div className="resident-details-info">

                    <h3>
                      Ana Souza
                    </h3>

                    <span className="active-tag">
                      Ativo
                    </span>

                    <p>⌂ Unidade: Bloco A - 101</p>
                    <p>▣ CPF: 123.456.789-00</p>
                    <p>✉ E-mail: ana@email.com</p>
                    <p>☎ Telefone: (79) 99999-0001</p>

                  </div>

                </div>

              </div>


              {/* VEÍCULO */}

              <div className="resident-side-card">

                <div className="side-card-header">

                  <h2>
                    🚗 Veículos Cadastrados
                  </h2>

                  <a href="#">
                    1 veículo
                  </a>

                </div>


                <div className="side-information">

                  <div className="side-information-icon">
                    🚗
                  </div>

                  <div>

                    <strong>
                      ABC-1234
                    </strong>

                    <span>
                      Toyota Corolla - Branco
                    </span>

                  </div>

                  <b>›</b>

                </div>

              </div>


              {/* EMERGÊNCIA */}

              <div className="resident-side-card">

                <div className="side-card-header">

                  <h2>
                    ☎ Contatos de Emergência
                  </h2>

                  <a href="#">
                    1 contato
                  </a>

                </div>


                <div className="side-information">

                  <div className="side-information-icon emergency">
                    👤
                  </div>

                  <div>

                    <strong>
                      Maria Souza
                    </strong>

                    <span>
                      (79) 98888-7777 - Mãe
                    </span>

                  </div>

                  <b>›</b>

                </div>

              </div>


              {/* AÇÕES */}

              <div className="resident-side-card quick-actions">

                <div className="side-card-header">

                  <h2>
                    ⚡ Ações Rápidas
                  </h2>

                </div>


                <button className="quick-action primary-action"
                onClick={() => setModalAberto(true)}>

                  <span>⊕</span>

                  Cadastrar Novo Morador

                </button>


                <button className="quick-action green-action"
                onClick={() => setModalAbertoUnidades(true)}>

                  <span>🏢</span>

                  Cadastrar Nova Unidade

                </button>


                <button className="quick-action purple-action">

                  <span>▤</span>

                  Visualizar Relatório de Moradores

                </button>

              </div>

            </div>

          </section>

        </main>

      </div>

      {modalAberto && (
        <NovoMoradorModal
          onClose={() => setModalAberto(false)}
          onCadastrar={cadastrarMorador}
      />
    )}

    {modalAbertoUnidades && (
  <NovaUnidadeModal
    onClose={() => setModalAbertoUnidades(false)}
    onCadastrar={cadastrarUnidade}
  />
)}

    

    </div>
  );
}

export default Moradores;