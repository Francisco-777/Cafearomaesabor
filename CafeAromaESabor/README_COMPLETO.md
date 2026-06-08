# 🍵 Café Aroma e Sabor - Sistema de Gestão de Estoque

Um sistema web completo desenvolvido com **Spring Boot** para gerenciamento de produtos, estoque e relatórios de uma cafeteria. O aplicativo oferece controle de acesso via autenticação, cadastro de produtos, movimentação de estoque e geração de relatórios.

---

## 📋 Índice

- [Visão Geral](#visão-geral)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Recursos Principais](#recursos-principais)
- [Arquitetura do Projeto](#arquitetura-do-projeto)
- [Instalação e Configuração](#instalação-e-configuração)
- [Como Executar](#como-executar)
- [Rotas da Aplicação](#rotas-da-aplicação)
- [Funcionalidades Detalhadas](#funcionalidades-detalhadas)
- [Estrutura do Banco de Dados](#estrutura-do-banco-de-dados)
- [Autenticação e Segurança](#autenticação-e-segurança)
- [Contribuindo](#contribuindo)
- [Licença](#licença)

---

## 🎯 Visão Geral

O **Café Aroma e Sabor** é uma solução integrada para gestão de negócios de cafeterias, permitindo:

- ✅ **Autenticação segura** de usuários
- ✅ **Cadastro e gerenciamento** de produtos de café
- ✅ **Controle de estoque** em tempo real
- ✅ **Registro de movimentações** de entrada e saída
- ✅ **Relatórios** de produtos e movimentações
- ✅ **Interface intuitiva** com Thymeleaf
- ✅ **Responsividade** em dispositivos diversos

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão | Descrição |
|---|---|---|
| **Java** | 21 | Linguagem de programação |
| **Spring Boot** | 4.0.6 | Framework web |
| **Spring Security** | 6.x | Autenticação e autorização |
| **Spring Data JPA** | - | Acesso a dados |
| **Thymeleaf** | - | Template engine |
| **MySQL** | - | Banco de dados relacional |
| **Maven** | - | Gerenciador de dependências |
| **Lombok** | - | Geração de getters/setters |

---

## ✨ Recursos Principais

### 1. **Autenticação e Segurança**
- Login seguro com Spring Security
- Validação de credenciais
- Sessão de usuário
- Logout com encerramento de sessão

### 2. **Gestão de Produtos**
- Cadastro de novos produtos com detalhes
- Atualização de informações de produtos
- Exclusão de produtos
- Busca por nome (case-insensitive)
- Visualização de lista completa

### 3. **Controle de Estoque**
- Registro de entradas de produtos
- Registro de saídas de produtos
- Verificação automática de quantidade mínima
- Atualização automática de quantidade disponível
- Histórico de movimentações

### 4. **Relatórios**
- Relatório de produtos cadastrados
- Relatório de movimentações de estoque
- Relatório de produtos com estoque baixo

### 5. **Dashboard Principal**
- Visão geral do sistema
- Acesso rápido às funcionalidades
- Informações resumidas

---

## 🏗️ Arquitetura do Projeto

```
CafeAromaESabor/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/cafearomaesabor/
│   │   │       ├── CafeAromaESaborApplication.java (Classe principal)
│   │   │       ├── Controller/
│   │   │       │   ├── PrincipalController.java (Dashboard)
│   │   │       │   ├── loginController.java (Autenticação)
│   │   │       │   ├── ProdutosController.java (CRUD de produtos)
│   │   │       │   ├── EstoqueController.java (Movimentação de estoque)
│   │   │       │   └── RelatoriosController.java (Relatórios)
│   │   │       ├── model/
│   │   │       │   ├── Produto.java (Entidade de produto)
│   │   │       │   ├── Usuario.java (Entidade de usuário)
│   │   │       │   └── MovimentacaoEstoque.java (Movimentação)
│   │   │       ├── repository/
│   │   │       │   ├── ProdutoRepository.java (DAO de produtos)
│   │   │       │   ├── UsuarioRepository.java (DAO de usuários)
│   │   │       │   └── MovimentacaoEstoqueRepository.java (DAO de movimentações)
│   │   │       └── config/
│   │   │           └── SecurityConfig.java (Configuração de segurança)
│   │   └── resources/
│   │       ├── application.properties (Configuração da app)
│   │       ├── static/
│   │       │   └── css/
│   │       │       └── style.css (Estilos CSS)
│   │       └── templates/
│   │           ├── login.html (Página de login)
│   │           └── html/
│   │               ├── principal.html (Dashboard)
│   │               ├── produtos.html (Gestão de produtos)
│   │               ├── estoque.html (Gestão de estoque)
│   │               └── relatorios.html (Relatórios)
│   └── test/
│       └── java/ (Testes unitários)
├── pom.xml (Dependências Maven)
└── README.md (Este arquivo)
```

---

## ⚙️ Instalação e Configuração

### Pré-requisitos
- ✅ Java 21 instalado
- ✅ Maven instalado
- ✅ MySQL 8.0+ instalado e rodando
- ✅ IntelliJ IDEA Community ou Ultimate Edition
- ✅ Git instalado

### Passo 1: Clone ou baixe o projeto
```bash
git clone https://github.com/seu-usuario/CafeAromaESabor.git
cd CafeAromaESabor
```

### Passo 2: Configure o banco de dados
Crie um banco de dados MySQL:
```sql
CREATE DATABASE cafe_aroma_sabor;
USE cafe_aroma_sabor;
```

### Passo 3: Configure as credenciais (application.properties)
Edite o arquivo `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cafe_aroma_sabor
spring.datasource.username=seu_usuario_mysql
spring.datasource.password=sua_senha_mysql
spring.jpa.hibernate.ddl-auto=update
```

### Passo 4: Instale as dependências
```bash
mvn clean install
```

---

## 🚀 Como Executar

### Opção 1: Via IntelliJ IDEA
1. Abra o projeto no IntelliJ IDEA
2. Aguarde o Maven sincronizar as dependências
3. Localize `CafeAromaESaborApplication.java`
4. Clique com botão direito → **Run CafeAromaESaborApplication**
5. Acesse: `http://localhost:8080`

### Opção 2: Via linha de comando
```bash
mvn spring-boot:run
```

### Opção 3: Via script
Execute o arquivo `run.bat` (Windows):
```bash
run.bat
```

---

## 📍 Rotas da Aplicação

| Rota | Método | Descrição |
|---|---|---|
| `/` | GET | Página de login |
| `/principal` | GET | Dashboard principal |
| `/produtos` | GET | Lista de produtos |
| `/produtos/cadastrar` | POST | Cadastra novo produto |
| `/produtos/atualizar` | POST | Atualiza produto existente |
| `/produtos/excluir` | POST | Exclui um produto |
| `/produtos/pesquisar` | GET | Busca produtos por nome |
| `/estoque` | GET | Página de movimentação de estoque |
| `/estoque/movimentacao` | POST | Registra entrada/saída |
| `/relatorios` | GET | Página de relatórios |
| `/logout` | GET | Faz logout do usuário |

---

## 🎨 Funcionalidades Detalhadas

### 🔐 Autenticação (loginController)
- **Endpoint GET `/`**: Exibe página de login
- Validação via Spring Security
- Gerenciamento de sessão com HttpSession
- Redirecionamento automático após login

```java
@GetMapping
public String showLoginPage() {
    return "login";
}
```

### 📦 Gestão de Produtos (ProdutosController)

#### Listar Produtos
- **GET `/produtos`**: Retorna lista de todos os produtos
- Dados vinculados ao modelo Thymeleaf

#### Cadastrar Produto
- **POST `/produtos/cadastrar`**: Criar novo produto
- Validação de dados
- Tratamento de erros
- Feedback ao usuário

**Parâmetros:**
```
- codigo: String (código do produto)
- nome: String (nome do produto)
- descricao: String (descrição)
- estoqueMinimo: int (quantidade mínima)
- lote: String (número do lote)
- validade: String (data de validade - yyyy-MM-dd)
- quantidade: int (quantidade inicial)
```

#### Atualizar Produto
- **POST `/produtos/atualizar`**: Modifica produto existente
- Busca por ID
- Atualiza todos os campos

#### Excluir Produto
- **POST `/produtos/excluir`**: Remove produto do sistema
- Verifica existência antes de excluir

#### Pesquisar Produto
- **GET `/produtos/pesquisar`**: Busca por nome
- Case-insensitive
- Retorna produtos correspondentes

### 📊 Gestão de Estoque (EstoqueController)

#### Visualizar Movimentações
- **GET `/estoque`**: Lista todas as movimentações
- Exibe produtos disponíveis para seleção

#### Registrar Movimentação
- **POST `/estoque/movimentacao`**: Cria entrada ou saída
- Tipos: ENTRADA, SAIDA
- Valida quantidade em estoque
- Atualiza automaticamente quantidade do produto

**Parâmetros:**
```
- produtoId: Long (ID do produto)
- tipoMovimentacao: String (ENTRADA ou SAIDA)
- quantidade: int (quantidade movimentada)
- data: String (data/hora - yyyy-MM-dd'T'HH:mm)
```

**Lógica:**
- ENTRADA: Adiciona quantidade ao produto
- SAIDA: Remove quantidade (com validação de estoque mínimo)

### 📈 Relatórios (RelatoriosController)
- Dashboard com estatísticas
- Produtos cadastrados
- Movimentações recentes
- Produtos com estoque baixo

### 🏠 Dashboard Principal
- Visão geral do sistema
- Links rápidos para funcionalidades
- Informações resumidas

---

## 💾 Estrutura do Banco de Dados

### Tabela: `produto`
```sql
CREATE TABLE produto (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  codigo VARCHAR(50) UNIQUE NOT NULL,
  nome VARCHAR(100) NOT NULL,
  descricao VARCHAR(255),
  estoque_minimo INT NOT NULL,
  lote VARCHAR(50),
  validade DATE,
  quantidade INT NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### Tabela: `usuario`
```sql
CREATE TABLE usuario (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  email VARCHAR(100),
  ativo BOOLEAN DEFAULT TRUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Tabela: `movimentacao_estoque`
```sql
CREATE TABLE movimentacao_estoque (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  produto_id BIGINT NOT NULL,
  tipo_movimentacao VARCHAR(20) NOT NULL,
  quantidade INT NOT NULL,
  data DATETIME NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (produto_id) REFERENCES produto(id) ON DELETE CASCADE
);
```

---

## 🔒 Autenticação e Segurança

### Configuração de Segurança (SecurityConfig)
- Autenticação em memória via Spring Security
- Criptografia de senhas com BCryptPasswordEncoder
- Proteção de CSRF
- Gerenciamento de sessão
- Logout seguro

```java
// Exemplo de usuário padrão
usuario: user
senha: password
```

### Usuários Padrão
| Usuário | Senha |
|---|---|
| user | password |
| admin | admin123 |

> ⚠️ **Nota**: Altere as senhas padrão em produção!

---

## 📝 Modelos de Dados

### Classe Produto
- `id`: Identificador único
- `codigo`: Código único do produto
- `nome`: Nome do produto
- `descricao`: Descrição detalhada
- `estoqueMinimo`: Quantidade mínima permitida
- `lote`: Número do lote
- `validade`: Data de validade
- `quantidade`: Quantidade em estoque

### Classe Usuario
- `id`: Identificador único
- `username`: Nome de usuário
- `password`: Senha criptografada
- `email`: Email do usuário

### Classe MovimentacaoEstoque
- `id`: Identificador único
- `produto`: Referência ao produto
- `tipoMovimentacao`: ENTRADA ou SAIDA
- `quantidade`: Quantidad movimentada
- `data`: Data/hora da movimentação

---

## 🖥️ Interface do Usuário

### Temas e Estilos
- CSS responsivo
- Design moderno e intuitivo
- Compatível com navegadores modernos
- Modo mobile-friendly

### Componentes Principais
- Formulários de cadastro
- Tabelas com dados dinâmicos
- Mensagens de feedback
- Navegação intuitiva

---

## 🔄 Fluxo de Dados

1. **Usuário acessa** `http://localhost:8080`
2. **Sistema redireciona** para página de login
3. **Login realizado** → Acesso ao dashboard
4. **Navegação** entre módulos
5. **CRUD de produtos** com banco de dados
6. **Movimentações** atualizam estoque em tempo real
7. **Relatórios** consolidam dados

---

## 🐛 Tratamento de Erros

- Validação de dados de entrada
- Mensagens de erro claras ao usuário
- Logs detalhados no console
- Tratamento de exceções em Controllers

---

## 📦 Dependências Maven

```xml
- spring-boot-starter-data-jpa
- spring-boot-starter-thymeleaf
- spring-boot-starter-validation
- spring-boot-starter-web
- spring-boot-starter-security
- thymeleaf-extras-springsecurity6
- mysql-connector-j
- lombok
```

---

## 🤝 Contribuindo

Para contribuir com o projeto:

1. Faça um **fork** do repositório
2. Crie uma **branch** para sua feature (`git checkout -b feature/NovaFuncionalidade`)
3. **Commit** suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. **Push** para a branch (`git push origin feature/NovaFuncionalidade`)
5. Abra um **Pull Request**

---

## 📋 Roadmap Futuro

- [ ] Integração com APIs externas
- [ ] Gráficos mais avançados
- [ ] Exportação de relatórios em PDF
- [ ] Sistema de permissões granulares
- [ ] Notificações por email
- [ ] Integração com sistemas de pagamento
- [ ] Aplicativo mobile
- [ ] Dashboard em tempo real com WebSocket

---

## 📞 Suporte

Para dúvidas ou sugestões, abra uma **Issue** no repositório GitHub.

---

## 📄 Licença

Este projeto está sob a licença **MIT**. Veja o arquivo LICENSE para mais detalhes.

---

## 👨‍💻 Desenvolvedor

**Desenvolvido por:** Francisco  
**Disciplina:** Terceiro Semestre  
**Instituição:** [Sua Instituição]

---

**Última atualização:** Junho 2026  
**Versão:** 0.0.1-SNAPSHOT

---

## 📚 Referências e Documentação

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Guide](https://spring.io/projects/spring-security)
- [Thymeleaf Template Engine](https://www.thymeleaf.org/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Maven Documentation](https://maven.apache.org/guides/)

---

**🍵 Aproveite a sua xícara enquanto gerencia seu negócio! ☕**

