import { request } from "./mockApi";

// PERFIL DO MORADOR LOGADO

// Busca os dados do próprio morador
export function buscarEu() {
  return request("/api/v1/moradores/eu");
}

// Atualiza os dados do próprio morador
export function atualizarEu(dados) {
  return request("/api/v1/moradores/eu", { method: "PATCH", body: dados });
}

// GERENCIAMENTO DE MORADORES


// Lista todos os moradores
export function listarMoradores() {
  return request("/api/v1/moradores");
}

// Busca um morador específico pelo ID
export function buscarMoradorPorId(id) {
  return request(`/api/v1/moradores/${id}`);
}

// Edita um morador específico
export function atualizarMorador(id, dados) {
  return request(`/api/v1/moradores/${id}`, {
    method: "PATCH",
    body: dados,
  });
}

// Exclui um morador específico
export function excluirMorador(id) {
  return request(`/api/v1/moradores/${id}`, {
    method: "DELETE",
  });
}

export function cadastrarMorador(dados) {
  return request("/api/v1/auth/cadastro", {
    method: "POST",
    body: dados,
    auth: false
  });
}