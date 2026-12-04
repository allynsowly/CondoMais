import { request } from "./mockApi";

export function listarAreasComuns() {
  return request("/api/v1/area-comum");
}
