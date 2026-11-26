# API REST — endpoints e exemplos

Base URL: `http://localhost:8080`

Esta versão disponibiliza CRUD REST para quatro entidades: Equipamento, Técnico, Peça e Ordem de Serviço. As outras seis entidades possuem models e repositories, mas ainda não possuem controllers REST.

## Equipamentos

| Método | Endpoint | Resultado esperado |
|---|---|---|
| POST | `/api/equipamentos` | 201 Created |
| GET | `/api/equipamentos` | 200 OK |
| GET | `/api/equipamentos/{id}` | 200 ou 404 |
| GET | `/api/equipamentos/codigo/{codigo}` | 200 ou 404 |
| PUT | `/api/equipamentos/{id}` | 200 ou 404 |
| DELETE | `/api/equipamentos/{id}` | 204 ou 404 |

Exemplo de POST/PUT:

```json
{
  "name": "Compressor industrial",
  "assetCode": "COMP-001",
  "model": "X200",
  "manufacturer": "Fabricante Exemplo",
  "serialNumber": "SN-1001",
  "installationDate": "2025-04-10",
  "status": "ATIVO",
  "notes": "Equipamento da linha principal"
}
```

`name` e `assetCode` são obrigatórios. `assetCode` é único. `sector`, quando informado, deve usar uma referência no formato `{ "id": "ID_DO_SETOR" }`. Para localizar pelo código patrimonial, use `GET /api/equipamentos/codigo/{codigo}`. A busca é exata; se não houver correspondência, retorna 404.

## Técnicos

| Método | Endpoint | Resultado esperado |
|---|---|---|
| POST | `/api/tecnicos` | 201 Created |
| GET | `/api/tecnicos` | 200 OK |
| GET | `/api/tecnicos/{id}` | 200 ou 404 |
| GET | `/api/tecnicos/matricula/{matricula}` | 200 ou 404 |
| PUT | `/api/tecnicos/{id}` | 200 ou 404 |
| DELETE | `/api/tecnicos/{id}` | 204 ou 404 |

Exemplo de POST/PUT:

```json
{
  "name": "Carlos Souza",
  "registration": "TEC-001",
  "phone": "75999990000",
  "email": "carlos@empresa.com",
  "specialties": ["Mecânica industrial", "Hidráulica"],
  "status": "ATIVO"
}
```

`name` e `registration` são obrigatórios. Matrícula e e-mail (quando informado) não podem se repetir. Para localizar pelo número de matrícula, use `GET /api/tecnicos/matricula/{matricula}`. A busca é exata; se não houver correspondência, retorna 404.

## Peças

| Método | Endpoint | Resultado esperado |
|---|---|---|
| POST | `/api/pecas` | 201 Created |
| GET | `/api/pecas` | 200 OK |
| GET | `/api/pecas/{id}` | 200 ou 404 |
| GET | `/api/pecas/codigo/{codigo}` | 200 ou 404 |
| PUT | `/api/pecas/{id}` | 200 ou 404 |
| DELETE | `/api/pecas/{id}` | 204 ou 404 |

Exemplo de POST/PUT:

```json
{
  "name": "Rolamento industrial",
  "code": "PEC-001",
  "manufacturer": "Fabricante Exemplo",
  "unit": "UN",
  "unitPrice": 25.50,
  "stockQuantity": 10,
  "minimumStock": 2
}
```

`name`, `code` e `stockQuantity` são obrigatórios. O código não pode se repetir; quantidade em estoque, estoque mínimo e preço unitário não podem ser negativos. `minimumStock` e `unitPrice` são opcionais. `supplier`, quando informado, deve usar `{ "id": "ID_DO_FORNECEDOR" }` e apontar para um fornecedor cadastrado. Para localizar pelo código da peça, use `GET /api/pecas/codigo/{codigo}`. A busca é exata; se não houver correspondência, retorna 404.

## Ordens de serviço

| Método | Endpoint | Resultado esperado |
|---|---|---|
| POST | `/api/ordens-servico` | 201 Created |
| GET | `/api/ordens-servico` | 200 OK |
| GET | `/api/ordens-servico/{id}` | 200 ou 404 |
| GET | `/api/ordens-servico/codigo/{codigo}` | 200 ou 404 |
| PUT | `/api/ordens-servico/{id}` | 200 ou 404 |
| DELETE | `/api/ordens-servico/{id}` | 204 ou 404 |

Exemplo de POST/PUT (substitua os IDs):

```json
{
  "code": "OS-0001",
  "equipment": { "id": "ID_DO_EQUIPAMENTO" },
  "technician": { "id": "ID_DO_TECNICO" },
  "type": "PREVENTIVA",
  "priority": "ALTA",
  "status": "ABERTA",
  "openedAt": "2026-11-14T09:00:00",
  "failure": {
    "category": "MECANICA",
    "symptom": "Vibração acima do normal",
    "severity": "MEDIA"
  },
  "activities": [
    { "description": "Inspecionar o conjunto", "completed": false }
  ],
  "parts": []
}
```

O equipamento é obrigatório e precisa existir. Técnico, se informado, precisa existir. Para localizar uma ordem pela identificação de negócio, use `GET /api/ordens-servico/codigo/{codigo}`. A busca é exata; se não houver correspondência, retorna 404. Cada item de `parts` usa `part` como referência: `{ "part": { "id": "ID_DA_PECA" }, "quantity": 1, "unitPrice": 25.50 }`. A API confere existência e quantidade em estoque, mas não realiza baixa automática do estoque.

## Respostas de erro

O handler retorna 400 para validação/corpo inválido, 404 para referência ou registro inexistente e 409 para conflitos e chaves únicas duplicadas. Erros seguem o formato:

```json
{
  "status": 409,
  "erro": "Conflict",
  "mensagem": "Código patrimonial já cadastrado."
}
```

## Referências MongoDB

Os campos `sector`, `company`, `equipment`, `technician`, `supplier`, `serviceOrder` e `part` usam `@DocumentReference` e são recebidos no JSON como objetos contendo `id`. Os tipos incorporados `address`, `location`, `failure`, `activities` e `parts` pertencem aos documentos pai.
