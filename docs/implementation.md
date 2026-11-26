# Implementação

## Entidades e documentos incorporados

Foram mapeadas dez entidades conforme `modeling/entities.md`: Empresa, Setor, Equipamento, Técnico, OrdemServico, Peca, Fornecedor, Inspecao, PlanoManutencao e HistoricoManutencao.

As classes `Endereco`, `LocalizacaoSetor`, `Falha`, `Atividade` e `ItemPeca` não possuem `@Document`, pois são incorporadas em documentos principais ou arrays.

## Referências

As propriedades de referência usam tipos Java correspondentes à entidade de destino, com `@DocumentReference` e nomes de campo BSON explícitos, como `equipmentId`, `technicianId`, `sectorId`, `companyId`, `supplierId` e `partId`. Os services verificam a existência das referências usadas na criação/atualização das ordens de serviço e do setor do equipamento.

No JSON da API, uma referência é enviada como objeto com `id`, por exemplo `"equipment": { "id": "..." }`.

## CRUD REST

CRUD completo implementado para Equipamento, Técnico, Peça e Ordem de Serviço. As outras seis entidades têm model e repository, mas ainda não têm controllers REST nesta versão.

## Regras de negócio implementadas

1. O código patrimonial de equipamento é obrigatório e não pode se repetir.
2. A matrícula do técnico é obrigatória e única; e-mail, quando informado, também não pode se repetir.
3. O código da ordem de serviço é obrigatório e único; a ordem precisa apontar para equipamento existente.
4. Técnico e peças referenciados em uma ordem, quando informados, precisam existir.
5. A quantidade de cada peça na ordem deve ser positiva e não pode superar o estoque cadastrado. O sistema não efetua baixa automática de estoque.
6. O setor informado em um equipamento precisa existir.
7. Nome, código e quantidade em estoque são obrigatórios no cadastro de peça; o código é único.
8. Estoque, estoque mínimo e preço unitário não podem ser negativos. O estoque mínimo e o preço unitário são opcionais.
9. O fornecedor informado em uma peça precisa existir.

Os índices únicos de `assetCode`, `registration`, `code` de ordem e `code` de peça são declarados por `@Indexed(unique = true)`. A criação automática foi deixada desabilitada (`spring.data.mongodb.auto-index-creation=false`) para evitar colisões com documentos antigos que não têm esses campos. Os services também conferem duplicidade; depois de migrar dados, os índices únicos podem ser criados no MongoDB.

## Testes

Testes unitários com JUnit 5 e Mockito cobrem cenários de sucesso e falha dos quatro services REST. Eles não substituem um teste de integração com MongoDB real nem a execução manual no Insomnia.

## Limitações conhecidas

- A API REST ainda não oferece CRUD para Empresa, Setor, Fornecedor, Inspeção, Plano de Manutenção e Histórico de Manutenção.
- O estoque é validado, mas não é decrementado ao registrar uma ordem.
- Os scripts originais da pasta `mongodb/` foram preservados. Eles selecionam dois nomes de banco diferentes e alguns documentos de exemplo não refletem todos os campos obrigatórios do modelo Java. Além disso, `03_insert_data.js` apaga os documentos das coleções listadas antes de inserir exemplos. Consulte a seção 12 do README e use somente uma base descartável/de desenvolvimento.
