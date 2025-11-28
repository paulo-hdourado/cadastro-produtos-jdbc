# Sistema de Cadastro de Produtos (JDBC + Layers)

Projeto desenvolvido para prática de Arquitetura em Camadas e conexão com Banco de Dados (MySQL) utilizando Java Puro (sem frameworks).

## 🚀 Tecnologias Utilizadas
* **Java 21** (ou sua versão)
* **JDBC** (Java Database Connectivity)
* **MySQL** (Banco de Dados)
* **Padrão DAO** (Data Access Object)
* **Padrão Service/Repository**

## ⚙️ Funcionalidades (MVP 1.0)
- [x] Conexão segura com banco de dados (Connection Factory)
- [x] Cadastro de Produtos (INSERT)
- [x] Validação de Regras de Negócio (Camada Service)
- [x] Tratamento de Exceções Personalizadas
- [x] Interface via Console

## 📂 Arquitetura do Projeto
O sistema segue a divisão de responsabilidades:
1.  **App:** Interação com o usuário (Menu/Console).
2.  **Service:** Regras de negócio e validações.
3.  **DAO:** Comandos SQL e acesso a dados.
4.  **Model:** Representação dos objetos.
5.  **Infra:** Configuração de conexão.

## 🛠️ Como rodar este projeto
1. Clone o repositório.
2. Crie um banco de dados MySQL chamado `cadastro`.
3. Rode o script SQL:
   ```sql
   CREATE TABLE produtos (
     id INT PRIMARY KEY AUTO_INCREMENT,
     nome VARCHAR(100),
     preco DOUBLE
   );
   
4. Configure seu usuário e senha no arquivo `ConnectionFactory.java`.
5. Execute a classe `Cadastro.java` para iniciar o programa.