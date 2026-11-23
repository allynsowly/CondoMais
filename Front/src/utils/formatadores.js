export function formatarDataBR(dataISO) {
  if (!dataISO) return "";

  const data = new Date(dataISO.includes("T") ? dataISO : `${dataISO}T00:00:00`);

  if (Number.isNaN(data.getTime())) {
    return "";
  }

  return data.toLocaleDateString("pt-BR", {
    day: "2-digit",
    month: "2-digit",
    year: "numeric",
  });
}

export function formatarTelefone(valor = "") {
  const digitos = (valor || "").replace(/\D/g, "").slice(0, 11);

  if (digitos.length <= 2) return digitos;

  if (digitos.length <= 6) {
    return `(${digitos.slice(0, 2)}) ${digitos.slice(2)}`;
  }

  if (digitos.length <= 10) {
    return `(${digitos.slice(0, 2)}) ${digitos.slice(2, 6)}-${digitos.slice(6)}`;
  }

  return `(${digitos.slice(0, 2)}) ${digitos.slice(2, 7)}-${digitos.slice(7)}`;
}

export function rotuloApartamento(apartamento) {
  if (!apartamento) return "Apartamento";

  if (typeof apartamento === "string") return apartamento;

  const bloco = apartamento.bloco || apartamento.blocoNome || "";
  const numero = apartamento.numero || apartamento.apartamento || apartamento.identificacao || "";

  if (!bloco && !numero) return "Apartamento";

  return [bloco, numero].filter(Boolean).join(" - ");
}

export function rotuloApartamentoCompleto(apartamento) {
  if (!apartamento) return "Apartamento não informado";

  if (typeof apartamento === "string") return apartamento;

  const bloco = apartamento.bloco || apartamento.blocoNome || "";
  const numero = apartamento.numero || apartamento.apartamento || apartamento.identificacao || "";

  const texto = [bloco, numero].filter(Boolean).join(" - ");
  return texto || "Apartamento não informado";
}

export function dataLocal(dataISO, horario = "00:00") {
  if (!dataISO) return new Date();

  const hora = typeof horario === "string" ? horario : "00:00";
  const texto = `${dataISO}T${hora}:00`;
  const data = new Date(texto);

  return Number.isNaN(data.getTime()) ? new Date() : data;
}

export function paraISO(data) {
  const valor = data instanceof Date ? data : new Date(data);
  if (Number.isNaN(valor.getTime())) return "";
  return valor.toISOString().slice(0, 10);
}

export function hojeISO() {
  return new Date().toISOString().slice(0, 10);
}

export function diaDaSemana(dataISO) {
  if (!dataISO) return "";

  const data = new Date(`${dataISO}T00:00:00`);
  if (Number.isNaN(data.getTime())) return "";

  return data.toLocaleDateString("pt-BR", { weekday: "short" }).replace(".", "").trim();
}

export function diaDoMes(dataISO) {
  if (!dataISO) return "";

  const data = new Date(`${dataISO}T00:00:00`);
  if (Number.isNaN(data.getTime())) return "";

  return data.toLocaleDateString("pt-BR", { day: "numeric" });
}

export function mesAbreviado(dataISO) {
  if (!dataISO) return "";

  const data = new Date(`${dataISO}T00:00:00`);
  if (Number.isNaN(data.getTime())) return "";

  return data.toLocaleDateString("pt-BR", { month: "short" }).replace(".", "").trim();
}

export function hhmm(valor) {
  if (!valor) return "00:00";

  if (typeof valor === "string" && valor.includes(":")) {
    const [hora, minuto] = valor.split(":");
    return `${String(hora).padStart(2, "0")}:${String(minuto).padStart(2, "0")}`;
  }

  if (valor instanceof Date) {
    return valor.toLocaleTimeString("pt-BR", {
      hour: "2-digit",
      minute: "2-digit",
      hour12: false,
    });
  }

  return "00:00";
}

export const STATUS_RESERVA = {
  MARCADA: { classe: "agendada", rotulo: "Marcada" },
  CONCLUÍDA: { classe: "concluida", rotulo: "Concluída" },
  CANCELADA: { classe: "cancelada", rotulo: "Cancelada" },
};
