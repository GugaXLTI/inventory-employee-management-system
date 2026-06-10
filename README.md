# 🏢 Inventory and Employee Management System

Sistema de gestão integrado desenvolvido em Java para controle de **funcionários** e **componentes de estoque**, com suporte a categorização de itens. Projeto desenvolvido para praticar **Programação Orientada a Objetos (POO)**, **relacionamentos entre classes**, **CRUD completo** e **geração automática de IDs**.

## ✨ Funcionalidades

### 🔐 Autenticação
- Criação de conta única (usuário e senha)
- Login com validação de credenciais
- Logout e encerramento da sessão

### 👥 Gestão de Funcionários
- Cadastrar funcionário (nome, setor, função, cargo, salário)
- Consultar funcionário por ID
- Remover funcionário por ID

### 📦 Gestão de Componentes (Estoque)
- Cadastrar componente (nome, lote, quantidade)
- Adicionar categorias a um componente (relacionamento 1:N)
- Consultar componente por ID (com exibição de suas categorias)
- Remover componente por ID

### 🧠 Diferenciais Técnicos
- Geração automática de IDs para funcionários, componentes e categorias
- Relacionamento entre classes: `Componente` possui uma `ArrayList<Categoria>`
- Validações de estado (conta criada / login ativo) para todas as operações
- Menu interativo com `do-while` e `switch-case`

## 🛠️ Tecnologias utilizadas

- Java (JDK 11+)
- `ArrayList` para armazenamento em memória
- Eclipse IDE (compatível com qualquer IDE Java)
- Git e GitHub para versionamento

## 📂 Estrutura do projeto

inventory-employee-management-system/
├── src/
│ ├── Main.java # Menu principal e lógica de interação
│ ├── Funcionario.java # Classe Funcionário
│ ├── Componente.java # Classe Componente (com lista de Categorias)
│ └── Categoria.java # Classe Categoria (vinculada a Componente)
└── README.md


## 🚀 Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/GugaXLTI/inventory-employee-management-system.git

3. Abra o projeto em sua IDE Java favorita.

4. Compile e execute a classe Main.java.

5. Siga as opções do menu para criar conta, fazer login e gerenciar funcionários/componentes.

# 📌 Exemplo de uso

[1] - CRIAR CONTA.
[2] - LOGIN.
[3] - CADASTRAR FUNCIONÁRIO.
[4] - CONSULTAR FUNCIONÁRIO.
[5] - REMOVER FUNCIONÁRIO
[6] - CADASTRAR COMPONENTE.
[7] - ADICIONAR CATEGORIA AO COMPONENTE.
[8] - CONSULTAR COMPONENTE.
[9] - REMOVER COMPONENTE.
[10] - LOGOUT 
[11] - SAIR

# 📚 Conceitos aplicados

1 - Programação Orientada a Objetos (POO): classes, objetos, atributos, métodos
 
2 - Composição: Componente contém uma lista de Categoria

3 - CRUD (Create, Read, Delete) para múltiplas entidades

4 - Controle de estado da aplicação com variáveis booleanas

5 - Geração automática de IDs (auto-increment)

6 - Estruturas de repetição e condicionais aninhadas

## 🔄 Próximos passos (sugestões de melhoria)

1 - Editar/atualizar dados de funcionários e componentes

2 - Persistência em arquivo (salvar dados ao encerrar)

3 - Interface gráfica (JavaFX) ou Web (Spring Boot)

4 - Testes unitários com JUnit

# 👨‍💻 Autor
# **Gustavo Piteira** – [GitHub](https://github.com/GugaXLTI)
