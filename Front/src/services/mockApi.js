
const API_URL = "http://localhost:8080";

const dadosMock = {
  "/api/v1/avisos": [
    {
      id: 1,
      titulo: "Reforma do salão de festas",
      corpo: "A partir da próxima semana, o salão de festas ficará em manutenção para pintura e reforço estrutural.",
      dataPublicacao: "2026-10-12",
    },
    {
      id: 2,
      titulo: "Coleta de recicláveis",
      corpo: "A coleta de recicláveis será realizada no próximo sábado às 08h, com ponto de entrega no pátio.",
      dataPublicacao: "2026-10-09",
    },
  ],

  "/api/v1/reservas/minhas": [
    {
      id: 1,
      areaComumNome: "Salão de Festas",
      data: "2026-10-20",
      horario: "18:00",
      status: "MARCADA",
    },
    {
      id: 2,
      areaComumNome: "Churrasqueira",
      data: "2026-10-18",
      horario: "19:30",
      status: "MARCADA",
    },
  ],

  "/api/v1/moradores/eu": {
    nome: "Morador",
    email: "morador@condominio.com",
    telefone: "(79) 99999-9999",
    apartamento: {
      id: 1,
      bloco: "A",
      numero: "101",
    },
  },

  "/api/v1/apartamentos": [
    { id: 1, bloco: "A", numero: "101" },
    { id: 2, bloco: "A", numero: "102" },
    { id: 3, bloco: "B", numero: "201" },
  ],

  "/api/v1/area-comum": [
    {
      id: 1,
      nome: "Salão de Festas",
      capacidade: 70,
      horarioFuncionamento: "08:00",
    },
    {
      id: 2,
      nome: "Churrasqueira",
      capacidade: 20,
      horarioFuncionamento: "09:00",
    },
  ],
};

function normalizarUrl(url) {
  const [basePath] = String(url).split("?");
  return basePath;
}


export async function request(url, options = {}) {
  const baseUrl = normalizarUrl(url);

  const {
    method = "GET",
    params = {},
    body,
    headers = {},
    auth = true,
  } = options;

  const query = new URLSearchParams(params);

  const urlCompleta = `${baseUrl}${
    query.toString() ? `?${query.toString()}` : ""
  }`;

  // REQUISIÇÕES REAIS AO BACKEND
  const rotasReais = [
    {
      path: "/api/v1/moradores",
      method: "GET",
    },
    {
      path: "/api/v1/auth/cadastro",
      method: "POST",
    },
    {
  path: "/api/v1/apartamentos",
  method: "GET",
},
{
  path: "/api/v1/apartamentos",
  method: "POST",
},
  ];

  const usarBackendReal = rotasReais.some(
    (rota) => rota.path === baseUrl && rota.method === method
  );

  if (usarBackendReal) {
    const cabecalhos = { ...headers };

    if (auth) {
      const token = localStorage.getItem("token");

      if (token) {
        cabecalhos.Authorization = `Bearer ${token}`;
      }
    }

    if (body !== undefined) {
      cabecalhos["Content-Type"] = "application/json";
    }

    const resposta = await fetch(`${API_URL}${urlCompleta}`, {
      method,
      headers: cabecalhos,
      body: body !== undefined ? JSON.stringify(body) : undefined,
    });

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

  // MOCKS DAS OUTRAS TELAS
  const dados = dadosMock[baseUrl] ?? [];

  if (method === "GET") {
    return dados;
  }

  if (method === "PATCH") {
    if (baseUrl === "/api/v1/moradores/eu") {
      return {
        ...dadosMock[baseUrl],
        ...(body || {}),
      };
    }

    return body ?? null;
  }

  if (method === "POST") {
    return {
      id: Date.now(),
      ...(body || {}),
    };
  }

  return dados;
}
