# Sistema de Gerenciamento de Ordens de Serviço e Manutenção

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![MongoDB](https://img.shields.io/badge/Database-MongoDB-green)
![Maven](https://img.shields.io/badge/Build-Maven-blue)
![Status](https://img.shields.io/badge/Status-Desenvolvimento-yellow)

## 1. Sobre o projeto

O **Sistema de Gerenciamento de Ordens de Serviço e Manutenção** é um projeto acadêmico desenvolvido com Java, Spring Boot, Spring Data MongoDB e MongoDB.

O objetivo é desenvolver uma aplicação capaz de organizar e gerenciar informações relacionadas à manutenção de equipamentos industriais, permitindo controlar equipamentos, técnicos, peças, fornecedores, inspeções, planos de manutenção e ordens de serviço.

O sistema foi pensado para representar o funcionamento de um ambiente industrial, no qual é necessário registrar falhas, acompanhar manutenções, controlar peças utilizadas e manter um histórico das intervenções realizadas.

Além de aplicar conceitos de programação orientada a objetos, o projeto utiliza um banco de dados NoSQL, relacionamentos entre documentos, documentos embutidos e desenvolvimento de uma API REST.

## 2. Objetivos

- Desenvolver uma API REST utilizando Java e Spring Boot.
- Aplicar conceitos de orientação a objetos.
- Implementar persistência de dados utilizando MongoDB.
- Modelar entidades e seus relacionamentos.
- Utilizar documentos embutidos e referências entre coleções.
- Implementar operações CRUD.
- Aplicar validações e regras de negócio.
- Garantir maior integridade e consistência dos dados.
- Realizar testes utilizando Insomnia e testes automatizados.

## 3. Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Spring Boot | Estrutura principal da aplicação |
| Spring Web | Criação dos endpoints REST |
| Spring Data MongoDB | Comunicação com o banco de dados |
| MongoDB | Banco de dados NoSQL |
| Maven | Gerenciamento de dependências |
| Jakarta Validation | Validação dos dados |
| JUnit | Testes automatizados |
| Mockito | Simulação de dependências nos testes |
| IntelliJ IDEA | Ambiente de desenvolvimento |
| Insomnia | Testes das requisições HTTP |
| Git e GitHub | Versionamento e hospedagem do código |

## 4. Arquitetura do sistema

O projeto utiliza uma arquitetura em camadas, separando as responsabilidades de cada parte da aplicação.

A comunicação entre as camadas acontece da seguinte maneira:

```text
             USUÁRIO / INSOMNIA
                     |
                     v
               API REST
                     |
                     v
                CONTROLLER
                     |
                     v
                 SERVICE
                     |
                     v
                REPOSITORY
                     |
                     v
                  MONGODB
```

### 4.1 Controller

O Controller é responsável por receber as requisições HTTP.

Ele identifica qual operação o usuário deseja realizar, recebe os dados enviados e encaminha a solicitação para a camada Service.

Exemplo de operações:

- Cadastrar um equipamento.
- Consultar um técnico.
- Atualizar uma ordem de serviço.
- Excluir um registro.

O Controller também define os códigos de resposta HTTP.

### 4.2 Service

O Service contém a lógica de negócio da aplicação.

É nessa camada que são realizadas as validações mais importantes antes de salvar ou modificar informações.

Exemplos:

- Verificar se um equipamento existe.
- Verificar se um técnico está cadastrado.
- Impedir uma ordem de serviço com dados inválidos.
- Verificar se uma operação pode ser realizada.

A separação dessa lógica permite manter os Controllers mais simples e organizados.

### 4.3 Repository

O Repository é responsável pela comunicação com o MongoDB.

Com o Spring Data MongoDB, podemos utilizar interfaces que herdam de `MongoRepository`.

Isso disponibiliza operações como:

- `save()` — salvar ou atualizar documentos.
- `findAll()` — consultar todos os registros.
- `findById()` — consultar por identificador.
- `deleteById()` — excluir por identificador.
- `existsById()` — verificar se um registro existe.

### 4.4 Model

A camada Model representa as entidades e estruturas de dados utilizadas no sistema.

Cada classe representa uma entidade ou um documento embutido.

As entidades principais são identificadas com `@Document`, enquanto os identificadores são representados por `@Id`.

Outras anotações importantes:

- `@Field`: permite definir o nome de um campo no MongoDB.
- `@DocumentReference`: representa uma referência entre documentos.
- `@NotBlank`: impede campos de texto vazios.
- `@NotNull`: exige que um campo seja informado.
- `@Valid`: ativa as validações dos objetos recebidos, quando utilizado no Controller.

## 5. Modelagem de dados

O sistema possui 10 entidades principais.

| Entidade | Responsabilidade |
|---|---|
| Empresa | Representa a empresa responsável pelo ambiente industrial. |
| Setor | Representa os setores existentes dentro da empresa. |
| Equipamento | Armazena os dados dos equipamentos industriais. |
| Técnico | Representa os profissionais responsáveis pelas manutenções. |
| Ordem de Serviço | Registra solicitações e atividades de manutenção. |
| Peça | Armazena informações sobre peças utilizadas nas manutenções. |
| Fornecedor | Representa os fornecedores de peças e materiais. |
| Inspeção | Registra inspeções realizadas nos equipamentos. |
| Plano de Manutenção | Define informações sobre manutenções planejadas. |
| Histórico de Manutenção | Armazena registros das intervenções realizadas. |

## Modelo Entidade-Relacionamento (MER)


```mermaid
erDiagram
    EMPRESA ||--o{ SETOR : possui
    SETOR o|--o{ EQUIPAMENTO : organiza
    EQUIPAMENTO ||--o{ ORDEM_SERVICO : recebe
    TECNICO o|--o{ ORDEM_SERVICO : atende
    FORNECEDOR o|--o{ PECA : fornece

    EQUIPAMENTO ||--o{ INSPECAO : recebe
    TECNICO ||--o{ INSPECAO : realiza

    EQUIPAMENTO ||--o{ PLANO_MANUTENCAO : possui
    EQUIPAMENTO ||--o{ HISTORICO_MANUTENCAO : registra
    TECNICO ||--o{ HISTORICO_MANUTENCAO : executa
    ORDEM_SERVICO ||--o| HISTORICO_MANUTENCAO : referencia

    ORDEM_SERVICO ||--o{ ITEM_PECA : incorpora
    PECA ||--o{ ITEM_PECA : identifica

    EMPRESA {
        ObjectId _id PK
        string name
        string cnpj
        string phone
        string email
        object address
    }

    SETOR {
        ObjectId _id PK
        string name
        string description
        object location
        ObjectId companyId
    }

    EQUIPAMENTO {
        ObjectId _id PK
        string name
        string assetCode UK
        string model
        string manufacturer
        string serialNumber
        date installationDate
        string status
        ObjectId sectorId
    }

    TECNICO {
        ObjectId _id PK
        string name
        string registration UK
        string phone
        string email UK
        array specialties
        string status
    }

    ORDEM_SERVICO {
        ObjectId _id PK
        string code UK
        ObjectId equipmentId
        ObjectId technicianId
        string type
        string priority
        string status
        date openedAt
        object failure
        array activities
        array parts
    }

    PECA {
        ObjectId _id PK
        string name
        string code UK
        string manufacturer
        string unit
        decimal unitPrice
        int stockQuantity
        int minimumStock
        ObjectId supplierId
    }

    FORNECEDOR {
        ObjectId _id PK
        string name
        string cnpj
        string phone
        string email
        object address
    }

    INSPECAO {
        ObjectId _id PK
        ObjectId equipmentId
        ObjectId technicianId
        date inspectionDate
        string status
        array findings
        string observations
    }

    PLANO_MANUTENCAO {
        ObjectId _id PK
        string name
        string description
        ObjectId equipmentId
        int frequencyDays
        date nextMaintenance
        array activities
        string status
    }

    HISTORICO_MANUTENCAO {
        ObjectId _id PK
        ObjectId equipmentId
        ObjectId serviceOrderId
        ObjectId technicianId
        date maintenanceDate
        string maintenanceType
        string description
        string observations
    }

    ITEM_PECA {
        ObjectId partId
        int quantity
        decimal unitPrice
    }
```



### 5.1 Documentos embutidos

Documentos embutidos são estruturas armazenadas dentro de outro documento no MongoDB.

Eles são úteis quando os dados fazem parte de uma entidade principal e normalmente são consultados junto com ela.

No projeto, alguns exemplos são:

**Endereco**

Representa informações de endereço que podem estar associadas a uma entidade.

**LocalizacaoSetor**

Representa informações relacionadas à localização de um setor.

**Falha**

Armazena informações sobre uma falha identificada em um equipamento.

**Atividade**

Representa uma atividade realizada durante uma manutenção.

**ItemPeca**

Representa uma peça utilizada dentro de uma ordem de serviço, incluindo informações como identificação, quantidade e outros dados definidos pelo modelo.

Exemplo conceitual:

```json
{
  "failure": {
    "category": "MECANICA",
    "symptom": "Vibração acima do normal",
    "severity": "MEDIA"
  },
  "activities": [
    { "description": "Inspecionar o conjunto", "completed": false }
  ]
}
```

Nesse exemplo, `falha` está dentro do documento principal, não sendo necessariamente uma coleção independente.

### 5.2 Referências entre documentos

Diferentemente dos documentos embutidos, as referências permitem que uma entidade esteja armazenada em uma coleção separada.

O documento principal mantém uma referência ao identificador de outro documento.

Exemplos de relacionamentos:

| Entidade de origem | Entidade relacionada | Relacionamento |
|---|---|---|
| Setor | Empresa | Um setor pertence a uma empresa. |
| Equipamento | Setor | Um equipamento pertence a um setor. |
| Ordem de Serviço | Equipamento | Uma ordem de serviço está associada a um equipamento. |
| Ordem de Serviço | Técnico | Uma ordem de serviço pode estar associada a um técnico. |
| Peça | Fornecedor | Uma peça está associada a um fornecedor. |
| Inspeção | Equipamento | Uma inspeção está associada a um equipamento. |
| Plano de Manutenção | Equipamento | Um plano está associado a um equipamento. |
| Histórico de Manutenção | Equipamento | Um histórico registra intervenções em um equipamento. |

**Por que utilizar referências?**

Porque algumas informações precisam existir independentemente e podem ser utilizadas por várias outras entidades.

Por exemplo, um equipamento pode possuir diversas ordens de serviço. Não seria interessante duplicar todos os dados do equipamento dentro de cada ordem.

Assim, armazenamos o equipamento separadamente e utilizamos seu identificador para estabelecer o relacionamento.

## 6. Funcionamento da lógica do sistema

Uma das principais funcionalidades do projeto é o gerenciamento das ordens de serviço.

O funcionamento implementado é:

1. O equipamento deve estar cadastrado.
2. Um técnico pode ser associado à ordem; se for informado, precisa estar cadastrado.
3. A ordem de serviço deve possuir um código único.
4. A ordem recebe a referência do equipamento e, opcionalmente, a referência do técnico.
5. As informações da falha e as atividades são armazenadas como documentos incorporados.
6. As peças utilizadas podem ser registradas como itens incorporados, cada um apontando para uma peça cadastrada.
7. O Service valida referências e quantidades antes de persistir a ordem.
8. O Controller retorna o status HTTP adequado.

### 6.1 Fluxo de criação de uma ordem de serviço

```text
        SOLICITAÇÃO DE MANUTENÇÃO
                   |
                   v
          RECEBER REQUISIÇÃO
                   |
                   v
       VALIDAR CÓDIGO E EQUIPAMENTO
                   |
                   v
       VERIFICAR EQUIPAMENTO NO BANCO
                   |
                   v
      VALIDAR TÉCNICO (SE INFORMADO)
                   |
                   v
     VALIDAR PEÇAS E QUANTIDADES (SE HOUVER)
                   |
                   v
       SALVAR ORDEM NO MONGODB
                   |
                   v
          RETORNAR RESPOSTA HTTP
```

Se alguma validação falhar, a operação é interrompida e uma resposta adequada é retornada.

## 7. Regras de negócio e integridade dos dados

As regras são verificadas na camada Service; as anotações Jakarta Validation também são ativadas nos Controllers por `@Valid`.

### Regra 1 — Campos obrigatórios

- Equipamento: `name` e `assetCode`.
- Técnico: `name` e `registration`.
- Ordem de serviço: `code` e referência para um equipamento existente.
- Cada item de peça, quando utilizado, deve ter uma peça cadastrada e quantidade maior que zero.

### Regra 2 — Controle de duplicidade

- `assetCode` não pode se repetir entre equipamentos.
- `registration` não pode se repetir entre técnicos.
- O e-mail, quando informado para um técnico, não pode pertencer a outro técnico.
- `code` não pode se repetir entre ordens de serviço.

### Regra 3 — Integridade das referências

- O setor informado em um equipamento precisa existir.
- O equipamento relacionado à ordem precisa existir.
- O técnico e as peças, quando informados na ordem, precisam existir.

### Regra 4 — Quantidade de peças

A quantidade informada no item deve ser positiva e não pode superar o estoque registrado para a peça. Nesta versão, o sistema apenas valida a disponibilidade; não realiza baixa automática do estoque.

### Proteção da integridade

A integridade é protegida por validações HTTP, verificações no Service, tratamento centralizado de exceções e declarações de índices únicos nos models. A criação automática dos índices está desabilitada por padrão para permitir o uso inicial de bases antigas com documentos incompletos; depois da migração/limpeza dos dados, os índices únicos devem ser criados no MongoDB para reforçar a proteção contra duplicidade concorrente.

## 8. Operações CRUD

CRUD representa as quatro operações fundamentais de manipulação de dados.

| Operação | Significado | Método HTTP |
|---|---|---|
| Create | Criar um registro | POST |
| Read | Consultar registros | GET |
| Update | Atualizar um registro | PUT |
| Delete | Excluir um registro | DELETE |

O sistema disponibiliza operações CRUD para quatro entidades principais:

- Equipamento.
- Técnico.
- Peça.
- Ordem de Serviço.

### 8.1 Códigos de resposta HTTP

| Código | Significado | Utilização |
|---|---|---|
| 200 | OK | Consulta ou atualização realizada. |
| 201 | Created | Registro criado com sucesso. |
| 204 | No Content | Exclusão realizada sem conteúdo de resposta. |
| 400 | Bad Request | Dados enviados inválidos. |
| 404 | Not Found | Registro não encontrado. |
| 409 | Conflict | Conflito de dados, como duplicidade. |

## 9. Como executar o projeto no computador

### 9.1 Pré-requisitos

Antes de executar o projeto, instale:

1. Java JDK 21.
2. IntelliJ IDEA.
3. MongoDB Community Server.
4. MongoDB Compass (opcional, mas recomendado).
5. Insomnia.

Verifique a instalação do Java:

```powershell
java -version
```

Verifique a instalação do Maven:

```powershell
mvn -version
```

Caso o comando `mvn` não seja reconhecido, verifique se o Maven está instalado e configurado no PATH. Se o projeto possuir Maven Wrapper, também poderá ser utilizado o `mvnw.cmd`.

### 9.2 Configuração do MongoDB

Após instalar o MongoDB, certifique-se de que o serviço esteja em execução.

O endereço local padrão é:

```text
mongodb://localhost:27017
```

O banco utilizado pelo projeto deve ser configurado no arquivo:

```text
src/main/resources/application.properties
```

Exemplo de configuração:

```properties
spring.application.name=maintenance-service-orders

spring.data.mongodb.uri=mongodb://localhost:27017/maintenance_service_orders
```

Caso o arquivo já possua outras configurações, preserve-as e ajuste somente os parâmetros necessários.

O nome do banco utilizado é:

```text
maintenance_service_orders
```

O MongoDB cria o banco e as coleções quando os documentos são inseridos, caso não tenham sido criados anteriormente.

### 9.3 Abrindo o projeto no IntelliJ IDEA

1. Abra o IntelliJ IDEA.
2. Selecione **Open**.
3. Localize a pasta `maintenance-service-orders`.
4. Selecione o arquivo `pom.xml` ou a pasta raiz do projeto.
5. Aguarde o Maven carregar as dependências.
6. Confira se o projeto está utilizando o JDK 21.
7. Aguarde a indexação terminar.

### 9.4 Executando a aplicação

Localize a classe principal:

```text
MaintenanceServiceOrdersApplication.java
```

Ela deve estar dentro do pacote principal do projeto.

Clique com o botão direito na classe e selecione:

```text
Run 'MaintenanceServiceOrdersApplication'
```

Também é possível executar pelo terminal, na pasta que contém o `pom.xml`:

```powershell
mvn spring-boot:run
```

Quando a aplicação iniciar corretamente, o console deverá indicar que o Spring Boot foi iniciado.

A porta padrão da aplicação Spring Boot é:

```text
8080
```

Se nenhuma porta diferente estiver configurada, a API estará disponível em:

```text
http://localhost:8080
```

## 10. Testando a API com Insomnia

A API fica disponível em `http://localhost:8080` quando a aplicação está em execução.

### 10.1 Criando um ambiente

No Insomnia, crie um Environment chamado `Local` com:

```json
{
  "base_url": "http://localhost:8080"
}
```

Use `{{ _.base_url }}` no início das URLs.

### 10.2 Equipamentos

**Cadastrar equipamento — POST `{{ _.base_url }}/api/equipamentos`**

Body → JSON:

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

`name` e `assetCode` são obrigatórios. `assetCode` não pode ser repetido. A resposta esperada é HTTP 201 e contém o `id` criado. Guarde esse identificador para os testes de consulta, atualização e exclusão.

**Listar — GET `{{ _.base_url }}/api/equipamentos`**

**Buscar por ID — GET `{{ _.base_url }}/api/equipamentos/ID_DO_EQUIPAMENTO`**

**Buscar por código patrimonial — GET `{{ _.base_url }}/api/equipamentos/codigo/COMP-001`**

A busca por código patrimonial é exata e retorna o equipamento completo; um código não cadastrado retorna 404.

**Atualizar — PUT `{{ _.base_url }}/api/equipamentos/ID_DO_EQUIPAMENTO`**

O PUT recebe o objeto completo. Exemplo de body: envie novamente todos os campos que deseja manter, alterando somente o valor necessário.

**Excluir — DELETE `{{ _.base_url }}/api/equipamentos/ID_DO_EQUIPAMENTO`**

A resposta esperada para exclusão é HTTP 204 sem corpo.

### 10.3 Técnicos

**Cadastrar — POST `{{ _.base_url }}/api/tecnicos`**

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

`name` e `registration` são obrigatórios. A matrícula não pode se repetir. O e-mail, quando informado, também não pode estar cadastrado em outro técnico.

As demais operações são:

- GET `{{ _.base_url }}/api/tecnicos`
- GET `{{ _.base_url }}/api/tecnicos/ID_DO_TECNICO`
- GET `{{ _.base_url }}/api/tecnicos/matricula/TEC-001` — localizar pela matrícula (busca exata)
- PUT `{{ _.base_url }}/api/tecnicos/ID_DO_TECNICO`
- DELETE `{{ _.base_url }}/api/tecnicos/ID_DO_TECNICO`

### 10.4 Peças

**Cadastrar peça — POST `{{ _.base_url }}/api/pecas`**

Body → JSON:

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

`name`, `code` e `stockQuantity` são obrigatórios. O código não pode se repetir. Estoque, estoque mínimo e preço unitário não podem ser negativos. `minimumStock` e `unitPrice` são opcionais. O campo `supplier` também é opcional; quando informado, use `{ "id": "ID_DO_FORNECEDOR" }` de um fornecedor existente.

As demais operações são:

- GET `{{ _.base_url }}/api/pecas`
- GET `{{ _.base_url }}/api/pecas/ID_DA_PECA`
- GET `{{ _.base_url }}/api/pecas/codigo/PEC-001` — localizar pelo código (busca exata)
- PUT `{{ _.base_url }}/api/pecas/ID_DA_PECA`
- DELETE `{{ _.base_url }}/api/pecas/ID_DA_PECA`

**Importante:** o cadastro/atualização de peça registra a quantidade informada. A inclusão de uma peça em uma ordem de serviço apenas valida a disponibilidade; não realiza baixa automática do estoque.

### 10.5 Ordens de serviço

Primeiro cadastre um equipamento e copie o `id` devolvido. Depois envie a ordem:

**Cadastrar — POST `{{ _.base_url }}/api/ordens-servico`**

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

Substitua os identificadores pelos valores retornados pela sua API. O campo `technician` é opcional; quando informado, o ID deve existir. `equipment` é obrigatório e precisa apontar para um equipamento cadastrado. `code` deve ser único.

Para testar peças utilizadas, cadastre primeiro uma peça pelo endpoint `POST /api/pecas` e copie o ID retornado. Depois use este formato dentro do array `parts`:

```json
{
  "part": { "id": "ID_DA_PECA" },
  "quantity": 1,
  "unitPrice": 25.50
}
```

A aplicação verifica se a peça existe e se a quantidade solicitada não supera o estoque registrado. **Ela não baixa o estoque automaticamente.**

As demais operações são:

- GET `{{ _.base_url }}/api/ordens-servico`
- GET `{{ _.base_url }}/api/ordens-servico/ID_DA_ORDEM`
- GET `{{ _.base_url }}/api/ordens-servico/codigo/OS-0001` — localizar pelo código (busca exata)
- PUT `{{ _.base_url }}/api/ordens-servico/ID_DA_ORDEM`
- DELETE `{{ _.base_url }}/api/ordens-servico/ID_DA_ORDEM`

### 10.6 Testes de erro

| Cenário | Resultado esperado |
|---|---:|
| Equipamento sem `name` ou `assetCode` | 400 |
| Matrícula de técnico repetida | 409 |
| `assetCode`, matrícula, código de peça ou código de OS repetido | 409 |
| Buscar ID inexistente | 404 |
| Peça com estoque, estoque mínimo ou preço unitário negativo | 400 |
| Peça com fornecedor inexistente | 404 |
| Ordem sem equipamento | 400 |
| Ordem com equipamento/técnico/peça inexistente | 404 |
| Quantidade de peça maior que o estoque | 409 |
| Excluir registro inexistente | 404 |

Os códigos são os mapeados pelo tratamento de exceções da aplicação. Para testar duplicidade, use uma base de desenvolvimento. A criação automática de índices está desabilitada por padrão; as verificações de duplicidade também são executadas nos services.

## 11. Testes automatizados

Os testes de unidade utilizam JUnit 5 e Mockito. Eles verificam as regras dos services sem depender de uma instância real do MongoDB.

Cobertura incluída:

- Equipamento: criação válida, código patrimonial duplicado, setor inexistente, pesquisa por código, tratamento de código não encontrado e preservação do ID na atualização.
- Técnico: criação, matrícula duplicada, e-mail duplicado, pesquisa por matrícula e tratamento de matrícula não encontrada.
- Peça: criação válida, código duplicado, estoque negativo, fornecedor inexistente, consulta por ID e código, tratamento de código não encontrado, atualização com preservação de ID e exclusão.
- Ordem de serviço: criação com equipamento existente, equipamento inexistente, código duplicado, estoque insuficiente de peça, pesquisa por código e tratamento de código não encontrado.

Na pasta do projeto, execute:

```powershell
mvn test
```

Para executar a aplicação após os testes:

```powershell
mvn spring-boot:run
```

Os testes unitários não substituem o teste manual da conexão com MongoDB e das requisições no Insomnia. A validação final de ponta a ponta deve ser feita em um banco de desenvolvimento.

## 12. Consultas e scripts MongoDB

A pasta `mongodb/` foi preservada com os scripts e dados da atividade de modelagem. **Atenção à divergência já existente nos arquivos:** `01_database.js`, `02_collections.js` e `04_queries` selecionam o banco `industrial_maintenance`, enquanto `03_insert_data.js` e `05_relations` selecionam `maintenance_service_orders`. A aplicação Java usa `maintenance_service_orders` por padrão.

Por isso, não execute todos os scripts em sequência esperando que consultem o mesmo banco. Antes de utilizá-los em conjunto, escolha um único nome de banco e ajuste cópias dos scripts ou sua configuração local. O conteúdo original foi mantido nesta correção.

**Atenção:** o script `03_insert_data.js` executa `deleteMany({})` nas coleções do banco `maintenance_service_orders` antes de inserir dados de demonstração. Ele apaga os documentos existentes dessas coleções. Não o execute em uma base com dados que você deseja preservar; utilize somente uma base descartável/de desenvolvimento.

A aplicação cria coleções ao inserir os primeiros documentos. Os models declaram índices únicos para `equipamento.assetCode`, `tecnico.registration`, `ordem_servico.code` e `peca.code`, mas a criação automática está desabilitada por padrão para evitar falha ao abrir a base legada com documentos de exemplo sem todos esses campos. As regras também são conferidas nos services. Depois de limpar/migrar os dados antigos, os índices únicos podem ser criados no banco escolhido.

Conexão padrão:

```powershell
mongosh "mongodb://localhost:27017/maintenance_service_orders"
```

Para visualizar as coleções:

```javascript
show collections
```

Os nomes das coleções usados pelos models Java são `empresa`, `setor`, `equipamento`, `tecnico`, `ordem_servico`, `peca`, `fornecedor`, `inspecao`, `plano_manutencao` e `historico_manutencao`.

## 13. Estrutura do projeto

```text
maintenance-service-orders/
├── src/
│   ├── main/
│   │   ├── java/br/com/maintenance/
│   │   │   ├── controller/       # 4 controllers REST
│   │   │   ├── exception/        # exceções e handler HTTP
│   │   │   ├── model/            # 10 documentos + classes incorporadas
│   │   │   ├── repository/       # 10 interfaces MongoRepository
│   │   │   ├── service/          # regras de negócio dos 4 CRUDs
│   │   │   └── MaintenanceServiceOrdersApplication.java
│   │   └── resources/application.properties
│   └── test/java/br/com/maintenance/service/
│       ├── EquipamentoServiceTest.java
│       ├── PecaServiceTest.java
│       ├── TecnicoServiceTest.java
│       └── OrdemServicoServiceTest.java
├── modeling/                    # modelagem original da atividade
├── mongodb/                     # scripts e arquivos JSON originais
├── docs/
│   ├── api.md
│   ├── architecture.md
│   ├── implementation.md
│   └── TESTES-MANUAIS.md
├── pom.xml
├── .gitignore
└── README.md
```

Os diretórios `modeling/` e `mongodb/` foram mantidos a partir do material recebido. As classes incorporadas `Endereco`, `LocalizacaoSetor`, `Falha`, `Atividade` e `ItemPeca` ficam dentro de `model/` e não representam collections independentes.

## 14. Como explicar o projeto durante a apresentação

Esta seção funciona como um roteiro de revisão para compreender a lógica do sistema.

### 14.1 Como iniciar a apresentação

"Nosso projeto consiste em um sistema de gerenciamento de ordens de serviço e manutenção industrial. Desenvolvemos uma API REST utilizando Java e Spring Boot, com persistência de dados no MongoDB.

A ideia é organizar informações de equipamentos, técnicos, peças e manutenções, permitindo registrar e consultar ordens de serviço de maneira estruturada."

### 14.2 Por que escolhemos MongoDB?

"O MongoDB é um banco de dados NoSQL orientado a documentos. Diferentemente de bancos relacionais tradicionais, ele armazena informações em documentos BSON, que possuem uma estrutura semelhante ao JSON.

Essa característica permite trabalhar com documentos embutidos e referências entre coleções, possibilitando representar diferentes tipos de relacionamentos."

### 14.3 Qual é a função do Controller?

"O Controller recebe as requisições HTTP enviadas pelo usuário ou pelo Insomnia. Ele identifica a operação solicitada e encaminha os dados para o Service."

### 14.4 Qual é a função do Service?

"O Service concentra as regras de negócio. Antes de salvar ou atualizar alguma informação, ele pode verificar se os dados são válidos e se os documentos relacionados existem."

### 14.5 Qual é a função do Repository?

"O Repository faz a comunicação com o banco de dados. Utilizamos o Spring Data MongoDB para facilitar operações de consulta, inserção, atualização e exclusão."

### 14.6 Qual é a diferença entre documento embutido e referência?

"Um documento embutido fica armazenado dentro de outro documento. Ele é utilizado quando as informações pertencem diretamente à entidade principal.

Já uma referência aponta para outro documento armazenado separadamente. Isso evita duplicação de informações e permite reutilizar entidades."

### 14.7 Como funciona o cadastro de uma ordem de serviço?

"Primeiro, a aplicação recebe os dados enviados pelo usuário. O Controller encaminha a requisição para o Service, que verifica os dados e os relacionamentos necessários. Depois, o Repository realiza a persistência no MongoDB. Por fim, a API retorna uma resposta HTTP informando o resultado da operação."

### 14.8 Como testamos o sistema?

"A API pode ser testada pelo Insomnia enviando requisições HTTP. Com ele podemos verificar os métodos POST, GET, PUT e DELETE, os códigos de resposta e o comportamento das validações."

## 15. Perguntas que podem aparecer na apresentação

**1. O que é uma API REST?**

É uma interface que permite a comunicação entre sistemas por meio de requisições HTTP, utilizando métodos como GET, POST, PUT e DELETE.

**2. O que é CRUD?**

É o conjunto de quatro operações fundamentais: criar, consultar, atualizar e excluir registros.

**3. O que é MongoDB?**

É um banco de dados NoSQL orientado a documentos, que armazena informações em estruturas BSON.

**4. O que é uma Collection?**

É um agrupamento de documentos no MongoDB, semelhante conceitualmente a uma tabela em bancos relacionais.

**5. O que é um documento?**

É uma estrutura que armazena os dados de um registro no MongoDB, organizada em campos e valores.

**6. O que é ObjectId?**

É um identificador utilizado pelo MongoDB para identificar documentos de maneira única.

**7. Por que utilizamos String para representar o ID no Java?**

Porque o identificador ObjectId do MongoDB pode ser representado como uma String na aplicação, facilitando sua utilização nos Controllers, Services e Repositories.

**8. O que significa `@Document`?**

É uma anotação do Spring Data MongoDB que identifica uma classe como documento persistido em uma coleção.

**9. O que significa `@Id`?**

Identifica o atributo que representa a chave de identificação do documento.

**10. Para que serve `MongoRepository`?**

Disponibiliza operações de persistência e consulta sem precisar implementar manualmente todas as operações básicas.

**11. Qual é a diferença entre Controller e Service?**

O Controller recebe as requisições. O Service executa a lógica de negócio.

**12. O que acontece quando o usuário envia informações inválidas?**

A aplicação deve validar os dados, interromper a operação quando necessário e retornar uma resposta HTTP adequada.

**13. Por que separar o sistema em camadas?**

Para organizar o código, separar responsabilidades, facilitar manutenção e permitir testes mais específicos.

**14. Como evitar referências para registros inexistentes?**

Consultando os documentos relacionados antes de salvar ou atualizar a entidade que depende deles.

**15. O que acontece quando uma ordem de serviço é cadastrada?**

O sistema recebe os dados, valida as informações, verifica os relacionamentos e salva o documento no MongoDB.

## 16. Evoluções futuras

Algumas melhorias que podem ser desenvolvidas posteriormente:

- Autenticação e autorização de usuários.
- Controle de permissões por perfil.
- Dashboard com indicadores de manutenção.
- Relatórios de ordens de serviço.
- Controle de estoque de peças.
- Notificações de manutenção preventiva.
- Histórico detalhado de alterações.
- Paginação e filtros avançados.
- Documentação interativa com Swagger/OpenAPI.
- Testes de integração com MongoDB.

## 17. Considerações finais

O projeto permite aplicar conhecimentos de Java, Spring Boot, MongoDB, modelagem de dados, orientação a objetos e desenvolvimento de APIs REST.

Além de atender a uma necessidade de organização de informações de manutenção industrial, sua estrutura possibilita evoluções futuras, mantendo separadas as responsabilidades de cada camada da aplicação.

O desenvolvimento também proporciona experiência prática com versionamento de código, documentação técnica, testes e integração entre diferentes tecnologias.

---

**Desenvolvido como projeto acadêmico — Sistemas de Informação.**

**Repositório:** [GitHub - maintenance-service-orders](https://github.com/Lucas07silva/maintenance-service-orders)


## 13. Preparação de apresentação (MongoDB + Insomnia)

Para preparar um ambiente com dados de demonstração e requisições prontas, consulte [`docs/GUIA-APRESENTACAO.md`](docs/GUIA-APRESENTACAO.md). O pacote inclui `mongodb/06_seed_apresentacao.js` (seed idempotente, sem apagar collections) e a coleção importável `insomnia/maintenance-service-orders-insomnia.json`.

**Atenção:** apenas Equipamento, Técnico, Peça e Ordem de Serviço possuem Controllers REST nesta versão. As outras collections/modelos são populadas pelo seed e consultadas pelo MongoDB Compass/mongosh; os objetos `Endereco`, `LocalizacaoSetor`, `Falha`, `Atividade` e `ItemPeca` são incorporados a documentos e não criam collections próprias. Não use o script antigo `03_insert_data.js` na preparação da apresentação: ele limpa coleções e usa campos de uma versão anterior.
