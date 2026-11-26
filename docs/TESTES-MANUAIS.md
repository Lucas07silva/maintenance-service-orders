# Roteiro de testes manuais no Insomnia

Use uma base MongoDB de desenvolvimento. Inicie o MongoDB e a aplicação Spring Boot antes de enviar requisições.

Base URL: `http://localhost:8080`

## 1. Equipamento

1. `POST /api/equipamentos` com JSON contendo `name` e `assetCode` e demais atributos desejados. Esperado: 201.
2. `GET /api/equipamentos`. Esperado: 200 e lista.
3. `GET /api/equipamentos/{id}` usando o ID retornado. Esperado: 200.
4. `GET /api/equipamentos/codigo/{codigo}` usando o `assetCode` cadastrado. Esperado: 200; teste um código inexistente e espere 404.
5. `PUT /api/equipamentos/{id}` com o objeto completo. Esperado: 200.
6. Tente cadastrar outro equipamento usando o mesmo `assetCode`. Esperado: 409.
7. `DELETE /api/equipamentos/{id}`. Esperado: 204.
8. Consulte novamente o mesmo ID. Esperado: 404.

## 2. Técnico

1. `POST /api/tecnicos` com `name` e `registration`. Esperado: 201.
2. `GET /api/tecnicos` e `GET /api/tecnicos/{id}`. Esperado: 200.
3. `GET /api/tecnicos/matricula/{matricula}` usando a `registration` cadastrada. Esperado: 200; matrícula inexistente deve retornar 404.
4. Cadastre outro técnico com a mesma `registration`. Esperado: 409.
5. Cadastre outro técnico com e-mail já utilizado. Esperado: 409.
6. Teste PUT e DELETE com o ID retornado. Esperado: 200 e 204.

## 3. Peça

1. `POST /api/pecas` com `name`, `code` e `stockQuantity`. Esperado: 201.
2. `GET /api/pecas` e `GET /api/pecas/{id}`. Esperado: 200.
3. `GET /api/pecas/codigo/{codigo}` usando o `code` cadastrado. Esperado: 200; código inexistente deve retornar 404.
4. Cadastre outra peça com o mesmo `code`. Esperado: 409.
5. Tente cadastrar quantidade em estoque negativa, estoque mínimo negativo ou preço unitário negativo. Esperado: 400.
6. Se informar `supplier`, use o ID de um fornecedor existente; referência inexistente deve retornar 404.
7. `PUT /api/pecas/{id}` com o objeto completo. Esperado: 200 e ID preservado.
8. `DELETE /api/pecas/{id}`. Esperado: 204; depois consulte o mesmo ID e espere 404.

## 4. Ordem de serviço

1. Cadastre primeiro um equipamento e guarde seu ID.
2. Cadastre um técnico e guarde seu ID (opcional para a ordem).
3. `POST /api/ordens-servico` com `code` e `equipment: { "id": "..." }`. Esperado: 201.
4. `GET /api/ordens-servico/codigo/{codigo}` usando o código cadastrado. Esperado: 200; código inexistente deve retornar 404.
5. Tente criar outra ordem com o mesmo `code`. Esperado: 409.
6. Tente criar ordem sem equipamento. Esperado: 400.
7. Tente usar um ID de equipamento que não existe. Esperado: 404.
8. Teste GET, PUT e DELETE. Esperado: 200, 200 e 204.

## 5. Formato dos erros

Os erros possuem `status`, `erro` e `mensagem`. Exemplos: 400 para JSON/campos inválidos, 404 para ID ou referência inexistente, 409 para duplicidade e conflito de estoque.

As pesquisas por código/matrícula são exatas e complementam — não substituem — a pesquisa por ID. Os testes unitários podem ser executados com `mvn test`. Os testes manuais devem ser feitos fora de bancos de produção.
