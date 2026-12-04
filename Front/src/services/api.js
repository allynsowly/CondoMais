const API_URL = "http://localhost:8080";

export async function request(url, options = {}) {
  const {
    method = "GET",
    params = {},
    body,
    headers = {},
    auth = true,
  } = options;

  // Monta os parâmetros da URL, quando existirem.
  const query = new URLSearchParams(params);
  const urlCompleta = `${API_URL}${url}${
    query.toString() ? `?${query.toString()}` : ""
  }`;

  // Prepara os cabeçalhos da requisição.
  const cabecalhos = {
    ...headers,
  };

  // Envia o token nas requisições autenticadas.
  if (auth) {
    const token = localStorage.getItem("token");

    if (token) {
      cabecalhos.Authorization = `Bearer ${token}`;
    }
  }

  // Envia o corpo como JSON somente quando houver dados.
  if (body !== undefined) {
    cabecalhos["Content-Type"] = "application/json";
  }

  const resposta = await fetch(urlCompleta, {
    method,
    headers: cabecalhos,
    body: body !== undefined ? JSON.stringify(body) : undefined,
  });

  // Algumas respostas, como 204 No Content, não possuem JSON.
  const texto = await resposta.text();
  const dados = texto ? JSON.parse(texto) : null;

  if (!resposta.ok) {
    throw new Error(
      dados?.mensagem ||
      dados?.message ||
      dados?.erro ||
      dados?.error ||
      `Erro na requisição: ${resposta.status}`
    );
  }

  return dados;
}