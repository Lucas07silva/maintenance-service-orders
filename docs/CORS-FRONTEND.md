# Integração com o front-end local

Foi adicionada a classe `src/main/java/br/com/maintenance/config/CorsConfig.java` para permitir chamadas do front-end Vite local às rotas `/api/**`.

Origens liberadas:
- `http://localhost:5173`
- `http://127.0.0.1:5173`

Após atualizar o projeto, reinicie o Spring Boot. O front-end usa por padrão `http://localhost:8080` como endereço da API.
