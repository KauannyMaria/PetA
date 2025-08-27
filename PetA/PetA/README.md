# PetA - Sistema de Agendamento para Petshop

Sistema de agendamento para petshop desenvolvido em Java com JPA e MySQL.

## Funcionalidades

- Cadastro de clientes e funcionários
- Cadastro de animais (cachorros e gatos)
- Agendamento de serviços (banho e tosa)
- Emissão de recibos de agendamento

## Tecnologias Utilizadas

- Java 11
- JPA (Jakarta Persistence)
- Hibernate
- MySQL
- Maven

## Estrutura do Banco de Dados

O projeto utiliza mapeamento ORM com as seguintes características:
- Herança com estratégia JOINED
- Relacionamentos One-to-Many e Many-to-One
- Tabelas: pessoa, cliente, funcionario, animal, cachorro, gato, servico_banho, servico_tosa, agendamento

## Configuração

1. Instalar e configurar MySQL
2. Criar banco de dados `petshop_db`
3. Configurar usuário e senha no arquivo `persistence.xml`
4. Executar o Maven para baixar as dependências
5. Executar a classe `PetshopSistema`

## Como Executar

```bash
mvn compile
mvn exec:java -Dexec.mainClass="pessoa.PetshopSistema"