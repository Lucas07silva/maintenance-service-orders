# Front-end — Sistema de Gerenciamento de Ordens de Serviço e Manutenção

Interface React + TypeScript + Vite para o back-end Spring Boot/MongoDB existente.

## Requisitos
- Node.js 20.19+ ou 22.12+
- Back-end Spring Boot em `http://localhost:8080`
- MongoDB conforme configuração do back-end

## Executar no Windows (PowerShell)
1. Extraia esta pasta para um local de sua preferência.
2. Abra o terminal dentro da pasta `maintenance-service-orders-frontend`.
3. Instale as dependências:
   ```powershell
   npm install
   ```
4. Inicie o front-end:
   ```powershell
   npm run dev
   ```
5. Abra o endereço exibido pelo Vite (normalmente `http://localhost:5173`).

O endereço da API padrão é `http://localhost:8080`. Para alterar, copie `.env.example` para `.env` e ajuste `VITE_API_URL`.

## Integração existente
O front-end usa os endpoints identificados no projeto:
- `GET/POST /api/equipamentos`; `GET/PUT/DELETE /api/equipamentos/{id}`
- `GET/POST /api/tecnicos`; `GET/PUT/DELETE /api/tecnicos/{id}`
- `GET/POST /api/pecas`; `GET/PUT/DELETE /api/pecas/{id}`
- `GET/POST /api/ordens-servico`; `GET/PUT/DELETE /api/ordens-servico/{id}`

As telas consultam a API em tempo real. Não há banco local ou dados simulados para substituir o back-end.

## Observações importantes
- A versão analisada do back-end possui controladores CRUD para Equipamentos, Técnicos, Peças e Ordens de Serviço.
- Empresa, Setor, Fornecedor, Inspeção, Plano de Manutenção e Histórico possuem modelos/repositórios, mas não possuem controladores REST nesta versão. Esses itens aparecem identificados como “Em breve” e não são apresentados como funcionais.
- A tela de dashboard calcula contagens a partir dos registros retornados pela API. O gráfico mensal é apenas uma visualização ilustrativa derivada do total atual, pois a API não oferece endpoint de série histórica.
- A OS pode referenciar equipamento e técnico por objeto contendo `id`, de acordo com os campos `@DocumentReference` do modelo. Teste a integração com a base de apresentação antes de uso operacional.
- O cadastro de equipamento não exibe seleção de setor e o de peça não exibe fornecedor, pois esses cadastros ainda não possuem endpoints REST disponíveis.
- A aplicação não implementa login/autenticação, pois o back-end analisado também não disponibiliza autenticação.
- O serviço de OS valida referências e disponibilidade das peças no back-end, mas não realiza baixa automática do estoque. O front-end não simula essa baixa.

## CORS
Se o navegador bloquear a comunicação por CORS, configure o back-end para permitir `http://localhost:5173`. Isso é uma configuração do Spring Boot; não desative a segurança do navegador.
