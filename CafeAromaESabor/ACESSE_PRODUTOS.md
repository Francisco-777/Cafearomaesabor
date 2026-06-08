http://localhost:9090/produtos## 🚀 Como Acessar a Página de Produtos

### ✅ **Problema Resolvido!**

A página de cadastro de produtos foi corrigida com as seguintes melhorias:

1. ✅ Campo **Código** adicionado ao formulário
2. ✅ Tabela agora exibe **produtos cadastrados dinamicamente**
3. ✅ Função de **excluir** implementada
4. ✅ **Tokens CSRF** adicionados para segurança
5. ✅ Formatação de datas em **DD/MM/YYYY**

---

### 📍 **Acessar a Aplicação**

**URL:** `http://localhost:9090/produtos`

**Porta:** 9090

---

### 🏁 **Como Iniciar a Aplicação**

#### **Opção 1: Execute o arquivo INICIAR_APLICACAO.bat**
- Clique duas vezes em: `INICIAR_APLICACAO.bat`
- A aplicação iniciará automaticamente

#### **Opção 2: Use o Terminal**
```bash
cd C:\Users\TIDEV41\Documents\Francisco\terceirosemestre\CafeAromaESabor
mvnw spring-boot:run
```

#### **Opção 3: Use a IDE (IntelliJ)**
- Abra o projeto
- Clique em Run > Run 'CafeAromaESaborApplication'

---

### ⏳ **Tempo de Inicialização**

A primeira inicialização leva cerca de **30-40 segundos**. 

**Indicadores de sucesso:**
- A aplicação mostrará: `Tomcat started on port 8080`
- Nenhuma mensagem de erro

---

### 📝 **Como Usar a Página de Produtos**

#### **Cadastrar um Novo Produto:**

1. Acesse: `http://localhost:9090/produtos`
2. Preencha o formulário:
   - **Código:** 001
   - **Nome:** Café Premium
   - **Descrição:** Café de alta qualidade
   - **Estoque Mínimo:** 10
   - **Lote:** A001
   - **Validade:** 2026-12-31
   - **Quantidade:** 50
3. Clique no botão **"Cadastrar"**
4. ✅ O produto aparecerá imediatamente na tabela abaixo!

#### **Excluir um Produto:**
- Clique no botão **"Excluir"** na linha do produto
- Confirme a exclusão
- O produto será removido imediatamente

#### **Pesquisar um Produto:**
- Digite o nome na barra de pesquisa
- Clique em "Pesquisar"

---

### 🔑 **Credenciais de Acesso**

Se solicitado login:
- **Usuário:** (verificar na página de login)
- **Senha:** (verificar na página de login)

---

### ⚠️ **Se a Página Não Abrir:**

1. **Verifique a porta:**
   - Abra: `http://localhost:9090`
   - Se não funcionar, tente: `http://127.0.0.1:9090`

2. **Reinicie a aplicação:**
   ```bash
   taskkill /F /IM java.exe
   mvnw clean spring-boot:run
   ```

3. **Limpe cache do navegador:**
   - Pressione: `Ctrl + Shift + Delete`
   - Limpe e recarregue

---

### 📊 **Dados do Banco de Dados**

- **Banco:** MySQL
- **Servidor:** localhost:3306
- **Nome DB:** cafearomaesabor
- **Usuário:** root
- **Senha:** Senai@2024

---

### ✨ **Alterações Realizadas**

**Arquivo:** `src/main/resources/templates/html/produtos.html`
- Adicionado campo `Código` no formulário
- Modificada tabela para exibir produtos do banco
- Adicionado loop `th:each` para iterar produtos
- Adicionado botão de exclusão funcional
- Formatação de datas com Thymeleaf

**Arquivo:** `src/main/resources/application.properties`
- Alterada porta de 80 para 9090

---

**Sucesso! Agora os produtos cadastrados aparecerão na tabela dynamicamente! 🎉**

