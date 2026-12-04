import { request } from "./mockApi";

export function listarAvisos() {
  return request("/api/v1/avisos");
}
