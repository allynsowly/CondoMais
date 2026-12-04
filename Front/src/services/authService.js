import { request } from "./api";

export function fazerLogin(email, senha) {
  return request("/api/v1/auth/login", {
    method: "POST",
    auth: false,
    body: {
      email,
      senha,
    },
  });
}