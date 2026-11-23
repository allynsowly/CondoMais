export function ordenarAvisos(avisos = []) {
  return [...avisos].sort((a, b) => {
    const dataA = new Date(a.dataPublicacao || 0).getTime();
    const dataB = new Date(b.dataPublicacao || 0).getTime();
    return dataB - dataA;
  });
}

export function avisoRecente(aviso) {
  if (!aviso?.dataPublicacao) return false;

  const data = new Date(aviso.dataPublicacao).getTime();
  const agora = Date.now();
  const diff = agora - data;

  return diff <= 7 * 24 * 60 * 60 * 1000;
}
