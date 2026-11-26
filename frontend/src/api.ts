import axios from 'axios'

export const api = axios.create({
  baseURL: import.meta.env.VITE_API_URL || 'http://localhost:8080',
  headers: { 'Content-Type': 'application/json' },
  timeout: 12000
})

export type Entity = Record<string, any> & { id?: string }

export const endpoints = {
  equipamentos: '/api/equipamentos',
  tecnicos: '/api/tecnicos',
  pecas: '/api/pecas',
  ordens: '/api/ordens-servico'
}

export async function listResource(path: string): Promise<Entity[]> {
  const { data } = await api.get(path)
  return Array.isArray(data) ? data : []
}
export async function saveResource(path: string, item: Entity) {
  const payload = { ...item }
  delete payload.id
  if (item.id) return (await api.put(`${path}/${item.id}`, payload)).data
  return (await api.post(path, payload)).data
}
export async function deleteResource(path: string, id: string) {
  await api.delete(`${path}/${id}`)
}
export function getErrorMessage(error: any) {
  if (error?.response?.data?.message) return error.response.data.message
  if (error?.response?.data?.errors) return JSON.stringify(error.response.data.errors)
  if (error?.code === 'ECONNABORTED') return 'A API demorou para responder. Tente novamente.'
  if (error?.code === 'ERR_NETWORK') return 'Não foi possível conectar à API. Verifique se o Spring Boot está ativo em localhost:8080 e se o CORS está liberado.'
  return error?.message || 'Ocorreu um erro inesperado.'
}
