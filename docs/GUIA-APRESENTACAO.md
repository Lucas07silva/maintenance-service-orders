# Guia de apresentação — Insomnia e MongoDB

Este pacote prepara dados de demonstração para o projeto `maintenance-service-orders`.

## O que está incluído

- `mongodb/06_seed_apresentacao.js`: popular as 10 collections existentes no modelo Java, com dados de exemplo ligados por referências.
- `insomnia/maintenance-service-orders-insomnia.json`: coleção Insomnia com requisições prontas para os quatro módulos que realmente possuem Controllers REST.
- O Environment da coleção contém `base_url` e os IDs/códigos determinísticos criados pelo seed.

## 1. Banco utilizado pela aplicação

O `application.properties` da versão atual aponta, por padrão, para:

```text
mongodb://localhost:27017/maintenance_service_orders
```

Portanto, o banco de demonstração é `maintenance_service_orders`.

## 2. Popular o MongoDB com dados de apresentação

Com o serviço do MongoDB em execução, abra o terminal na raiz do projeto e rode:

```bash
mongosh "mongodb://localhost:27017/maintenance_service_orders" --file mongodb/06_seed_apresentacao.js
```

O script é idempotente: pode ser executado mais de uma vez. Ele usa `replaceOne` com `upsert: true` por `_id` fixo e **não executa `deleteMany()` nem apaga as collections**. Ele cria/atualiza somente os documentos de demonstração identificados pelos IDs reservados `66a000...`.

> Use um MongoDB local/de desenvolvimento. O seed substitui os documentos de demonstração que têm os mesmos `_id` fixos, mas não modifica os demais documentos. Não use em produção.

## 3. Importar as requisições no Insomnia

1. Abra o Insomnia.
2. Use **Import** / **Import Data** e selecione **From File**.
3. Escolha `insomnia/maintenance-service-orders-insomnia.json`.
4. Selecione o Environment **Base Environment**. A variável `base_url` já está configurada como `http://localhost:8080`.
5. Inicie a aplicação Spring Boot.
6. Execute primeiro os GETs de listagem, ID e código para mostrar os registros carregados.

As pastas da coleção são:

- `01 - Equipamentos`: POST, GET lista, GET por ID, GET por código e PUT.
- `02 - Técnicos`: POST, GET lista, GET por ID, GET por matrícula e PUT.
- `03 - Peças`: POST, GET lista, GET por ID, GET por código e PUT.
- `04 - Ordens de Serviço`: POST com relacionamentos, GET lista, GET por ID, GET por código e PUT.
- `05 - Validações e erros esperados`: duplicidades, referências inexistentes, campos inválidos e excesso de estoque.
- `99 - Exclusão de dados descartáveis`: requisições DELETE e GET posterior para demonstrar 404.

Os POSTs de criação usam códigos `AULA-POST-*`. Execute-os uma vez; se repetir, a API deve acusar duplicidade. Para repetir a demonstração, altere os códigos no Body ou restaure o seed e remova os registros criados pelo POST.

## 4. Sequência sugerida para apresentar em aula

1. Mostrar `GET` de listagem nas quatro rotas.
2. Pesquisar por código/matrícula e depois por ID.
3. Demonstrar `POST` e `PUT` de equipamento, técnico e peça.
4. Mostrar uma OS com equipamento, técnico e itens de peças; abrir o GET por ID para ver os documentos referenciados completos.
5. Demonstrar regras negativas em `05 - Validações` (409, 400 e 404).
6. Mostrar no GET de peça que a quantidade do estoque permanece igual depois da associação à OS: o service atual verifica a disponibilidade, mas não efetua baixa automática.
7. Por último, executar a pasta `99 - Exclusão...`, que usa registros isolados reservados para DELETE.

## 5. Collections e entidades do modelo

O seed popula estas 10 collections:

| Collection | Dados de demonstração | Possui Controller REST neste projeto? |
|---|---|---|
| `empresa` | 1 empresa | Não |
| `setor` | 2 setores ligados à empresa | Não |
| `equipamento` | 4 equipamentos | Sim |
| `tecnico` | 4 técnicos | Sim |
| `fornecedor` | 2 fornecedores | Não |
| `peca` | 5 peças | Sim |
| `ordem_servico` | 4 ordens | Sim |
| `inspecao` | 2 inspeções | Não |
| `plano_manutencao` | 2 planos | Não |
| `historico_manutencao` | 2 históricos | Não |

**Importante:** somente `Equipamento`, `Tecnico`, `Peca` e `OrdemServico` têm Controller/Service/Repository com endpoints REST nesta versão. `Empresa`, `Setor`, `Fornecedor`, `Inspecao`, `PlanoManutencao` e `HistoricoManutencao` possuem model e repository, mas não possuem CRUD HTTP implementado. Os seus documentos são inseridos pelo seed e podem ser conferidos no MongoDB Compass ou mongosh.

`Endereco`, `LocalizacaoSetor`, `Falha`, `Atividade` e `ItemPeca` são objetos embutidos/auxiliares, não collections independentes.

## 6. Conferir as collections no mongosh

```javascript
use maintenance_service_orders
show collections

db.empresa.countDocuments()
db.setor.countDocuments()
db.equipamento.countDocuments()
db.tecnico.countDocuments()
db.fornecedor.countDocuments()
db.peca.countDocuments()
db.ordem_servico.countDocuments()
db.inspecao.countDocuments()
db.plano_manutencao.countDocuments()
db.historico_manutencao.countDocuments()
```

Para conferir uma OS já populada:

```javascript
db.ordem_servico.findOne({ code: "AULA-2026-OS-001" })
```

Para conferir a peça que tem estoque baixo (2 unidades), usada no teste de excesso de consumo:

```javascript
db.peca.findOne({ code: "AULA-2026-PEC-004" })
```

## 7. Observações importantes

- O `03_insert_data.js` original foi preservado, mas ele apaga documentos antes de inserir dados e contém nomes de campos de uma versão antiga do modelo. **Não use esse script para a apresentação.** Use `06_seed_apresentacao.js`.
- O banco correto foi confirmado no `application.properties`: `maintenance_service_orders`. Os scripts originais `01_database.js` e `02_collections.js` ainda citam `industrial_maintenance`; este novo seed não depende deles.
- A coleção Insomnia inclui DELETEs apenas para registros descartáveis. Execute essa pasta somente no final.
