# 📤 Guia Completo: Enviando seu Projeto para GitHub com IntelliJ IDEA

Este guia passo a passo detalha como criar um repositório no GitHub e enviar seu projeto **Café Aroma e Sabor** utilizando a integração do IntelliJ IDEA.

---

## 📋 Índice

1. [Pré-requisitos](#pré-requisitos)
2. [Criar Repositório no GitHub](#criar-repositório-no-github)
3. [Configurar Git Localmente](#configurar-git-localmente)
4. [Integração com IntelliJ IDEA](#integração-com-intellij-idea)
5. [Fazer o Push do Projeto](#fazer-o-push-do-projeto)
6. [Verificar no GitHub](#verificar-no-github)
7. [Próximas Etapas](#próximas-etapas)
8. [Troubleshooting](#troubleshooting)

---

## ✅ Pré-requisitos

Antes de começar, certifique-se que você possui:

- ✅ **Git instalado** no computador ([Download Git](https://git-scm.com/))
- ✅ **Conta GitHub** criada ([Criar Conta](https://github.com/signup))
- ✅ **IntelliJ IDEA** instalado (Community ou Ultimate)
- ✅ **Seu projeto** já criado e funcional
- ✅ **SSH Key ou Token de Acesso** configurado no GitHub

### Verificar Instalação do Git
Abra o terminal/PowerShell e execute:
```powershell
git --version
```

---

## 🚀 Criar Repositório no GitHub

### Passo 1: Acesse GitHub.com
1. Vá para [github.com](https://github.com)
2. Faça login com sua conta

### Passo 2: Criar Novo Repositório
1. Clique no ícone de **+** (canto superior direito)
2. Selecione **New repository**

![Novo Repositório](https://docs.github.com/assets/cb-6736/images/help/repository/repo-create.png)

### Passo 3: Preencher Informações

**Nome do Repositório:**
```
CafeAromaESabor
```

**Descrição (opcional, recomendado):**
```
Sistema de gestão de estoque para cafeteria com Spring Boot, MySQL e Thymeleaf. 
Controle de produtos, movimentação de estoque, autenticação segura e relatórios.
```

### Passo 4: Selecionar Opções

- ☑️ **Public** (para compartilhar publicamente)
- ☐ **Private** (se preferir privado)

### Passo 5: Inicializar Repositório

**NÃO selecione:**
- ❌ Add a README file
- ❌ Add .gitignore
- ❌ Add a license

(Vamos fazer isso no IntelliJ)

### Passo 6: Criar Repositório
Clique em **Create repository**

Após criar, você verá uma tela com instruções. **Copie a URL HTTPS ou SSH**:
```
https://github.com/seu-usuario/CafeAromaESabor.git
```
ou
```
git@github.com:seu-usuario/CafeAromaESabor.git
```

---

## 🔧 Configurar Git Localmente

### Passo 1: Configurar Nome e Email
Abra PowerShell ou CMD e execute:

```powershell
git config --global user.name "Seu Nome"
git config --global user.email "seu.email@example.com"
```

Substitua pelos seus dados reais.

### Passo 2: Verificar Configuração
```powershell
git config --global --list
```

Você deverá ver:
```
user.name=Seu Nome
user.email=seu.email@example.com
```

### Passo 3: Configurar Credenciais (SSH ou HTTPS)

#### Opção A: HTTPS (Mais Fácil)
Se usar HTTPS, Git pedirá sua senha/token quando necessário.

#### Opção B: SSH (Recomendado)
Gere uma chave SSH:

1. Abra PowerShell
2. Execute:
```powershell
ssh-keygen -t ed25519 -C "seu.email@example.com"
```

3. Pressione Enter para aceitar o local padrão
4. Digite uma passphrase (ou deixe em branco)

5. Adicione a chave ao agent:
```powershell
ssh-add $env:USERPROFILE\.ssh\id_ed25519
```

6. Copie a chave pública:
```powershell
Get-Content $env:USERPROFILE\.ssh\id_ed25519.pub | Set-Clipboard
```

7. Vá para [GitHub SSH Keys](https://github.com/settings/keys)
8. Clique em **New SSH key**
9. Cole a chave e salve

---

## 🔗 Integração com IntelliJ IDEA

### Passo 1: Abrir o Projeto no IntelliJ

1. Abra seu projeto **CafeAromaESabor** no IntelliJ IDEA
2. Você deverá ver a estrutura do projeto no painel esquerdo

### Passo 2: Ativar Versão de Controle Git

#### Menu Approach:
1. Acesse **VCS** (menu superior)
2. Selecione **Enable Version Control Integration**
3. Escolha **Git** como sistema de versão

![Enable VCS](https://www.jetbrains.com/help/img/idea/enable_vcs.png)

### Passo 3: Criar arquivo .gitignore

O IntelliJ geralmente cria automaticamente. Se não:

1. **VCS** → **Git** → **Add .gitignore**
2. Selecione **Java** como template
3. Clique em **Create**

O arquivo será criado com conteúdo como:
```
# Compiled class file
*.class

# Log file
*.log

# Maven
target/
pom.xml.tag
pom.xml.releaseBackup

# IDE
.idea/
*.iml

# OS
.DS_Store
thumbs.db
```

### Passo 4: Configurar Git no IntelliJ

1. Acesse **File** → **Settings** (ou **IntelliJ IDEA** → **Preferences** no Mac)
2. Procure por **Version Control** → **Git**
3. Verifique que o caminho do Git está correto (geralmente é automático)
4. Clique **Test** para verificar a conexão
5. Clique **OK**

---

## 📤 Fazer o Push do Projeto

### Passo 1: Adicionar Arquivos ao Git

1. Na aba **Git** (inferior/lateral), você verá arquivos não rastreados
2. Acesse **VCS** → **Git** → **Add**

Ou selecione todos os arquivos:
- Pressione **Ctrl + Alt + A**

### Passo 2: Fazer o Commit Inicial

1. Acesse **VCS** → **Commit** (ou Ctrl + K)
2. Uma janela se abrirá mostrando os arquivos a serem commitados
3. Na caixa de mensagem, digite:
```
Commit inicial: Adiciona projeto Café Aroma e Sabor
```

4. Clique em **Commit**

Alternativa via terminal integrado:
```powershell
git add .
git commit -m "Commit inicial: Adiciona projeto Café Aroma e Sabor"
```

### Passo 3: Conectar ao Repositório Remoto

#### Via Menu:
1. Acesse **VCS** → **Git** → **Manage Remotes**
2. Clique em **+** para adicionar novo remoto
3. Nome: `origin`
4. URL: (cole a URL do GitHub que você copiou antes)
   ```
   https://github.com/seu-usuario/CafeAromaESabor.git
   ```
5. Clique **OK**

#### Via Terminal:
```powershell
git remote add origin https://github.com/seu-usuario/CafeAromaESabor.git
```

### Passo 4: Push para GitHub

#### Via Menu:
1. Acesse **VCS** → **Git** → **Push**
2. Verifique que está apontando para `origin/main`
3. Clique em **Push**

#### Via Terminal:
```powershell
git branch -M main
git push -u origin main
```

Se tudo correr bem, você verá uma mensagem de sucesso!

---

## ✅ Verificar no GitHub

### Confirmar Upload

1. Vá para seu repositório no GitHub: `https://github.com/seu-usuario/CafeAromaESabor`
2. Verifique se os arquivos aparecem
3. Você deverá ver:
   - Pasta `src/`
   - Arquivo `pom.xml`
   - Arquivo `README.md` ou `README_COMPLETO.md`
   - Arquivo `.gitignore`

### Adicionar Descrição ao Repositório

1. Na página do repositório, clique em **Edit** (ícone de engrenagem)
2. Preencha:
   - **Description**: 
     ```
     Sistema de gestão de estoque para cafeteria com Spring Boot, MySQL e Thymeleaf
     ```
   - **Website**: (deixe em branco ou adicione seu site)
   - **Topics**: adicione tags como `spring-boot`, `mysql`, `java`, `maven`

3. Clique em **Save**

---

## 🔄 Próximas Etapas: Git Workflow

### Faça Mudanças no Código
Quando você fizer alterações:

```powershell
# Ver quais arquivos foram alterados
git status

# Adicionar arquivos
git add .

# Ou adicionar arquivos específicos
git add src/main/java/seu-arquivo.java

# Fazer commit com mensagem descritiva
git commit -m "Descrição clara da mudança"

# Enviar para GitHub
git push origin main
```

### Workflow Recomendado no IntelliJ:
1. **Ctrl + K** → Abre janela de commit
2. Selecione arquivos
3. Escreva mensagem descritiva
4. Clique **Commit and Push** (se disponível) ou **Commit** e depois **Push**

---

## 🆘 Troubleshooting

### Erro: "Permission denied (publickey)"

**Solução SSH:**
```powershell
ssh -T git@github.com
```

Se falhar, reconfigure SSH do GitHub.

### Erro: "Authentication failed for HTTPS"

**Solução para HTTPS:**
1. Use um Personal Access Token em vez de senha
2. Gere em: [GitHub Settings > Developer settings > Personal access tokens](https://github.com/settings/tokens)
3. Use o token como senha quando solicitado

### Erro: "Detached HEAD state"

**Solução:**
```powershell
git checkout main
```

### Erro: "fatal: The current branch main is based off an invalid reference"

**Solução:**
```powershell
git branch -D main
git checkout -b main
git push -u origin main
```

---

## 📝 Templates de Mensagens de Commit

Recomendamos usar o padrão Conventional Commits:

```
feat: Adiciona nova funcionalidade
fix: Corrige um bug
docs: Atualiza documentação
style: Mudanças de formatação
refactor: Refatoração sem mudanças funcionais
perf: Melhoria de desempenho
test: Adiciona testes
chore: Atualização de dependências
```

### Exemplos:
```
git commit -m "feat: Adiciona busca de produtos por categoria"
git commit -m "fix: Corrige validação de estoque mínimo"
git commit -m "docs: Atualiza README com instruções de instalação"
```

---

## 🎯 Checklist Final

- ✅ Conta GitHub criada
- ✅ Repositório criado no GitHub
- ✅ Git instalado localmente
- ✅ Git configurado (nome e email)
- ✅ Arquivo .gitignore criado
- ✅ Projeto adicionado ao Git
- ✅ Commit inicial feito
- ✅ Remoto adicionado
- ✅ Push realizado
- ✅ Arquivos aparecem no GitHub
- ✅ README descritivo adicionado ao repositório

---

## 🤝 Colaboração

### Para adicionar colaboradores:
1. No GitHub, vá a **Settings** → **Collaborators**
2. Clique em **Add people**
3. Digite o nome do usuário
4. Selecione permissões

### Clonar repositório:
```powershell
git clone https://github.com/seu-usuario/CafeAromaESabor.git
cd CafeAromaESabor
```

---

## 📚 Recursos Adicionais

- [GitHub Docs](https://docs.github.com)
- [Git Documentation](https://git-scm.com/doc)
- [IntelliJ IDEA Git Integration](https://www.jetbrains.com/help/idea/using-git-integration.html)
- [Conventional Commits](https://www.conventionalcommits.org/)

---

## 🎉 Sucesso!

Seu projeto está agora no GitHub e pronto para ser compartilhado com o mundo! 🚀

**Próximos passos:**
- Compartilhe o link do repositório
- Configure Actions para CI/CD (opcional)
- Crie Issues para rastreamento de features
- Mantenha o README atualizado

---

**Última atualização:** Junho 2026  
**Versão:** 1.0

For more help, refer to [GitHub Guides](https://guides.github.com/)

