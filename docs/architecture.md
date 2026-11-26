# Arquitetura

A aplicação segue separação em camadas:

- `model`: dez documentos MongoDB e classes incorporadas.
- `repository`: interfaces `MongoRepository` para persistência e consultas derivadas.
- `service`: regras de negócio, verificações de duplicidade e validação de referências.
- `controller`: endpoints REST para Equipamento, Técnico e Ordem de Serviço.
- `exception`: conversão de erros de negócio e validação em respostas HTTP.

A aplicação usa Spring Boot 3.5.6, Java 21 e Spring Data MongoDB. O banco padrão é `maintenance_service_orders`, configurável por `MONGODB_URI`. As referências entre coleções são mapeadas com `@DocumentReference`; os dados que pertencem ao documento principal são incorporados como objetos ou arrays.

A classe principal fica no pacote `br.com.maintenance`, acima das demais camadas, permitindo o component scan padrão do Spring Boot.
