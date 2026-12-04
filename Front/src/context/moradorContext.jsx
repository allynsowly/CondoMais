import { createContext, useContext } from "react";

const MoradorContext = createContext(null);

const moradorPadrao = {
  nome: "Morador",
  email: "morador@condominio.com",
  telefone: "(79) 99999-9999",
  apartamento: {
    id: 1,
    bloco: "A",
    numero: "101",
  },
};

const lembretesPadrao = {
  lembretes: [],
  naoLidos: 0,
  permissao: "default",
  reservas: [],
  carregado: true,
  erro: false,
  marcarComoLidos: () => {},
  ativarNotificacoes: () => {},
  recarregar: async () => {},
};

export function useMorador() {
  const contexto = useContext(MoradorContext);

  if (!contexto) {
    return {
      morador: moradorPadrao,
      lembretes: lembretesPadrao,
      atualizarMorador: () => {},
    };
  }

  return contexto;
}

export function MoradorProvider({ children, value }) {
  return (
    <MoradorContext.Provider
      value={
        value ?? {
          morador: moradorPadrao,
          lembretes: lembretesPadrao,
          atualizarMorador: () => {},
        }
      }
    >
      {children}
    </MoradorContext.Provider>
  );
}
