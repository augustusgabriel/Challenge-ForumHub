# ForumHub API 🚀
O ForumHub é uma API REST desenvolvida como parte do challenge Fórum Hub do programa [Alura](https://www.alura.com.br/) + [Oracle Next Education (ONE)](https://www.oracle.com/br/education/oracle-next-education/).

O projeto simula o funcionamento de um fórum real, permitindo a gestão de tópicos, respostas, cursos e usuários, contando com persistência em banco de dados e segurança via tokens JWT.

## 🛠️ Tecnologias Utilizadas
* Java 21

* Spring Boot 3

* Spring Security (Autenticação e Autorização)

* JSON Web Token (JWT)

* Spring Data JPA

* MySQL

* Flyway (Migrações de banco de dados)

* Docker & Docker Compose

* Maven (Gerenciador de dependências)

## ✨ Funcionalidades
* CRUD de Tópicos: Criar, listar, detalhar, atualizar e excluir tópicos de discussão.

* Gestão de Usuários: Cadastro e autenticação de usuários.

* Segurança: Proteção de endpoints sensíveis através de autenticação stateless com tokens JWT.

* Validações: Regras de negócio aplicadas para evitar duplicidade de tópicos e garantir integridade dos dados.

* Migrações: Histórico de evolução do banco de dados automatizado com Flyway.

## 📋 Pré-requisitos
Antes de começar, você precisará ter instalado em sua máquina:

* JDK 21

* Maven

* Docker (opcional, para rodar o banco via Compose)

## ⚙️ Configuração e Instalação

#### 1. Clonar o Repositório
```
git clone https://github.com/augustusgabriel/Challenge-ForumHub.git

cd Challenge-ForumHub
```

#### 2. Variáveis de Ambiente

O projeto utiliza variáveis de ambiente para segurança. Existe um arquivo modelo chamado `env.example`.

1. Crie um arquivo chamado `.env` na raiz do projeto.

2. Copie o conteúdo de `env.example` para o seu `.env` e preencha com suas credenciais locais.

#### 3. Subir o Banco de Dados (Via Docker)

Se você tiver o Docker instalado, pode subir o banco de dados MySQL rapidamente:

    docker-compose up -d

## 🚀 Como Executar

Com o banco configurado e ativo, execute a aplicação via Maven:

    mvn spring-boot:run

A API estará disponível no seu navegador em `http://localhost:8080`.

## 📖 Exemplos de Uso

#### Autenticação (Login)

Para acessar a maioria dos endpoints, você deve primeiro possuir um usuário autenticado. Primeiro registre um usuário:

##### Endpoint: POST 
`http://localhost:8080/auth/register`

Payload:

JSON
```
{
    "username": "usuario",
    "email": "usuario@email.com",
    "senha": "12345678"
}
```
---

Faça a autenticação do usuário registrado para obter o token:

##### Endpoint: POST 
`http://localhost:8080/auth/login`

Payload:

JSON
```
{
    "username": "usuario",
    "senha": "12345678"
}
```
---

#### Criar um Novo Tópico
##### Endpoint: POST 

`http://localhost:8080/topicos` (Requer Header Authorization: Bearer <seu_token>)

Payload:

JSON
```
{
    "title": "Dúvida em Spring Boot",
    "content": "Como configurar o Spring Security?",
    "authorUsername": "Estudante",
    "categoryName": "Java Web"
}
```


## ⚖️ Licença

Este projeto foi desenvolvido para fins educacionais como parte do desafio Oracle Next Education.

## 🛠️ Próximos Passos (Roadmap)

O projeto está em desenvolvimento contínuo. As seguintes melhorias e funcionalidades estão planejadas:

* **Finalização do CRUD:** Implementar os métodos `PUT` e `DELETE` para as entidades de **Usuário** (User) e **Categoria** (Category).

* **Gestão de Respostas:** Implementar a lógica completa da entidade **Reply** (Respostas), permitindo a interação entre usuários nos tópicos.

* **Documentação Interativa:** Integrar o **Swagger (SpringDoc OpenApi)** para facilitar o teste dos endpoints e a visualização da documentação da API.

* **Testes Automatizados:** Criar uma pipeline de testes (Unitários e de Integração) utilizando **JUnit** e **Mockito** para garantir a estabilidade do código.

* **Containerização Total:** Adicionar o serviço do Spring Boot ao `compose.yaml`, permitindo que toda a aplicação (API + Banco de Dados) suba com um único comando `docker-compose up`.