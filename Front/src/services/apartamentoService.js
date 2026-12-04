
import { request } from "./mockApi";

function converterBlocoParaNumero(bloco) {
  if (typeof bloco === "string" && /^[A-E]$/i.test(bloco)) {
    return bloco.toUpperCase().charCodeAt(0) - 64;
  }

  return Number(bloco);
}

function converterBlocoParaLetra(apartamento) {
  if (
    apartamento &&
    typeof apartamento.bloco === "number" &&
    apartamento.bloco >= 1 &&
    apartamento.bloco <= 26
  ) {
    return {
      ...apartamento,
      bloco: String.fromCharCode(64 + apartamento.bloco),
    };
  }

  return apartamento;
}

export async function listarApartamentos() {
  const dados = await request("/api/v1/apartamentos");

  return Array.isArray(dados)
    ? dados.map(converterBlocoParaLetra)
    : [];
}

export async function criarApartamento({ bloco, andar, numero }) {
  const dados = await request("/api/v1/apartamentos", {
    method: "POST",
    body: {
      bloco: converterBlocoParaNumero(bloco),
      andar: Number(andar || 0),
      numero: Number(numero),
    },
  });

  return converterBlocoParaLetra(dados);
}
