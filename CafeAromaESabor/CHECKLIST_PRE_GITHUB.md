# ✅ CHECKLIST PRÉ-GITHUB - Verificação Final

Antes de enviador seu projeto para o GitHub, execute este checklist para garantir que tudo está pronto.

---

## 📋 CHECKLIST DE PREPARAÇÃO

### ✔️ CÓDIGO

- [ ] Projeto compila corretamente
- [ ] Sem erros no console
- [ ] Sem warnings importantes
- [ ] Todas as dependências no pom.xml
- [ ] Lombok está configurado
- [ ] Maven sincroniizou corretamente

### ✔️ BANCO DE DADOS

- [ ] application.properties configurado
- [ ] Credenciais corretas (localhost, usuário, senha)
- [ ] Banco de dados criado: `cafe_aroma_sabor`
- [ ] Sem dados sensíveis commitados
- [ ] Scripts SQL documentados (se houver)

### ✔️ SEGURANÇA

- [ ] Senhas/tokens NÃO estão no código
- [ ] application.properties NÃO tem credenciais reais
- [ ] .gitignore está configurado corretamente
- [ ] Nenhum arquivo sensível será commitado
- [ ] Chaves SSH/tokens configurados no GitHub

### ✔️ DOCUMENTAÇÃO

- [ ] README.md está completo
- [ ] Instruções de instalação claras
- [ ] Rotas da API documentadas
- [ ] Modelo de dados explicado
- [ ] Tecnologias listadas
- [ ] Como executar está explicado

### ✔️ CÓDIGO-FONTE

- [ ] Sem TODO/FIXME não resolv


dos
- [ ] Comentários em português/ingês claros
- [ ] Arquivo de configuração duplicado removido
- [ ] build/ e target/ não serão commitados
- [ ] IDE files (.idea/) será ignorado
- [ ] /target/ será ignorado

### ✔️ REPOSITÓRIO LOCAL

- [ ] `git init` já foi executado (se não tiver VCS)
- [ ] `.gitignore` foi criado
- [ ] Nenhuma senha em arquivos
- [ ] Estrutura de pastas clara
- [ ] README.md renomeado corretamente

### ✔️ GITHUB

- [ ] Conta GitHub criada
- [ ] Email verificado
- [ ] SSH key ou token gerado (se SSH)
- [ ] Repositório criado
- [ ] URL copiada e disponível

### ✔️ INTELLIJ IDEA

- [ ] Git integrado (VCS → Enable)
- [ ] Projeto aberto corretamente
- [ ] Terminal integrado testado
- [ ] Atalhos conhecidos (Ctrl+K, Ctrl+Shift+K)
- [ ] Configurações de Git verificadas

### ✔️ PRIMEIRA EXECUÇÃO

- [ ] Servidor inicia sem erros
- [ ] Página de login acessível
- [ ] Login funcionando
- [ ] Todas as rotas respondendo
- [ ] Mensagens de erro claras

---

## 🚨 ITENS CRÍTICOS (NÃO PULE)

✋ PARAR E REVISAR SE:

1. ❌ **Há senhas no código** → REMOVA!
2. ❌ **Há dados pessoais** → REMOVA!
3. ❌ **application.properties com real DB** → USE VARIÁVEIS/SECRETS!
4. ❌ **Projeto não compila** → CORRIJA ANTES!
5. ❌ **Há arquivos temporários** → LIMPE com `mvn clean`
6. ❌ **Git não está configurado** → CONFIGURE PRIMEIRO!

---

## 🔍 VERIFICAÇÃO DE SEGURANÇA

Antes do primeiro push, execute:

```powershell
# 1. Verifique se há files grandes que não deveriam está
git ls-files | Sort-Object -Property @{Expression={[IO.FileInfo]$_}.Length} -Descending | Select-Object -First 10

# 2. Procure por palavras-chave perigosas
git grep -i "password\|token\|secret\|api_key" HEAD

# 3. Verifique .gitignore
cat .gitignore

# 4. Simule um push sem fazer (dry-run)
git push origin main --dry-run
```

---

## ✨ VERIFICAÇÃO DE QUALIDADE

### Código
- [ ] Sem erros de sintaxe
- [ ] Nomes de variáveis significativos
- [ ] Métodos com responsabilidade única
- [ ] Sem código duplicado

### Documentação
- [ ] README completo
- [ ] Comentários onde necessário
- [ ] Exemplos de uso (se aplicável)
- [ ] Guias de contribuição (opcional)

### Testes
- [ ] Testes unitários passando
- [ ] Sem erros de integração
- [ ] Cobertura de testes > 60%

---

## 📦 CONTEÚDO QUE SERÁ COMMITADO

### SERÁ INCLUÍDO ✅

```
✓ src/main/java/              (Todo o código-fonte)
✓ src/main/resources/         (Templates, CSS, properties)
✓ src/test/                  (Testes)
✓ pom.xml                    (Dependências)
✓ mvnw, mvnw.cmd             (Maven Wrapper)
✓ README*.md                 (Documentações)
✓ GUIA*.md                   (Guias)
✓ .gitignore                 (Configuração Git)
✓ run.bat                    (Script de execução)
```

### NÃO SERÁ INCLUÍDO ❌

```
✗ /target/                   (Compilados - .gitignore)
✗ /build/                    (Build artifacts - .gitignore)
✗ .idea/                     (IDE settings - .gitignore)
✗ *.class                    (Compilados - .gitignore)
✗ .DS_Store                  (macOS files - .gitignore)
✗ Thumbs.db                  (Windows temp - .gitignore)
✗ application.properties.local  (Credenciais - .gitignore)
✗ *.tmp, *.bak              (Temp files - .gitignore)
```

---

## 🎯 ANTES DE CADA COMMIT

Use este checklist:

1. [ ] Fez suas mudanças no código
2. [ ] Compilou e testou localmente
3. [ ] Não há arquivos sensíveis sendo adicionados
4. [ ] git status mostra o que você espera
5. [ ] Mensagem de commit é descritiva
6. [ ] Não está fazendo commit de arquivo errado

```powershell
# Verifique o que será commitado
git status

# Veja as mudanças
git diff

# Faça commit apenas do necessário
git add .              # ou
git add arquivo.java   # arquivo específico

git commit -m "feat: Descrição clara"
```

---

## 🚀 ÚLTIMO PASSO ANTES DO PUSH

Execute isto no terminal:

```powershell
# Limpeze build anterior
mvn clean

# Compilar novamente
mvn compile

# Verificar status
git status

# Ver log de commits
git log --oneline -5

# SIMULADO um push (ver o que seria enviado)
git push origin main --dry-run
```

Se tudo passou, você pode fazer: `git push origin main`

---

## 📊 SUMÁRIO DE ARQUIVOS

Certifique-se que estes arquivos estão no repositório:

| Arquivo | Tipo | Necessário? |
|---------|------|-----------|
| pom.xml | Maven Config | ✅ SIM |
| src/ | Source Code | ✅ SIM |
| README.md | Documentation | ✅ SIM |
| .gitignore | Git Config | ✅ SIM |
| mvnw, mvnw.cmd | Build Script | ✅ SIM |
| GUIA*.md | Documentation | ⭐ RECOMENDADO |
| run.bat | Execution Script | ⭐ RECOMENDADO |

---

## 🔐 PROTEÇÃO DE DADOS SENSÍVEIS

### Arquivo: application.properties

```properties
# ❌ NÃO FAÇA ISSO (dados reais)
spring.datasource.url=jdbc:mysql://localhost:3306/cafe_aroma
spring.datasource.username=root
spring.datasource.password=minha_senha_123

# ✅ FAÇA ISTO (template/exemplo)
spring.datasource.url=jdbc:mysql://localhost:3306/cafe_aroma_sabor
spring.datasource.username=seu_usuario_mysql
spring.datasource.password=sua_senha_mysql
```

### USE .gitignore para:
- application-local.properties
- .env files
- Arquivos de configuração sensíveis

---

## ✔️ ANTES DE IR PARA O GITHUB

### Pergunte-se:

1. ✅ **Eu sentiria confortável em compartilhar este código com meu chefe?**
2. ✅ **Há alguma informação sensível visível?**
3. ✅ **O README explica bem o projeto?**
4. ✅ **O código compila sem erros?**
5. ✅ **Alguém conseguiria executar isto no computador dele?**

Se respondeu NÃO a algum: **NÃO FAÇA PUSH AINDA!**

---

## 📝 ROTEIRO FINAL

```
1. ☐ Revisar este checklist
2. ☐ Executar verificações de segurança
3. ☐ Fazer limpeza final (mvn clean)
4. ☐ Testar execução do projeto
5. ☐ Revisar git status
6. ☐ Fazer commit inicial
7. ☐ Adicionar remot (se não tiver)
8. ☐ Fazer push
9. ☐ Verificar no GitHub
10. ☐ Compartilhar link com outros
```

---

## 🚨 PROBLEMAS COMUNS

| Problema | Solução |
|----------|---------|
| maven pode não estar instalado | Reinstale ou use ./mvnw |
| Git não compila | Limpe: mvn clean ou delete target/ |
| Arquivo sensível foi commitado | git rm --cached arquivo + commit |
| Remoto não configurado | git remote add origin URL |
| Branch errada | git checkout main |
| Não consegue fazer push | Verifique permissões no GitHub |

---

## 📞 SE ALGO ESTÁ ERRADO

**Não tem certeza? Faça isso:**

```powershell
# Ver exatamente o que será enviado
git status
git diff HEAD

# Ver histórico de commits
git log --oneline -10

# Se cometeu erro, desfaça o último commit
git reset HEAD~1

# Se commitou arquivo errado
git rm --cached nome-do-arquivo
git commit --amend

# Se precisa forçar um push (use com cuidado!)
git push -f origin main      # ⚠️ CUIDADO!
```

---

## 🎓 NOTAS FINAIS

- ✅ Commits frequentes = backup melhor
- ✅ Mensagens descritivas = histórico útil  
- ✅ .gitignore bem feito = sem acidentes
- ✅ Documentação = código legível
- ✅ Código limpo = fácil manutenção

---

## 👍 VOCÊ ESTÁ PRONTO QUANDO:

- [ ] Compilou e testou com sucesso
- [ ] Não há warnings/erros importantes
- [ ] .gitignore está correto
- [ ] Sem dados sensíveis visíveis
- [ ] README está completo
- [ ] Repositório GitHub criado
- [ ] Git configurado localmente

---

**Então você pode dar:** `git push origin main` com confiança! 🚀

---

## 👉 PRÓXIMO PASSO

1. Abra [INDICE_CENTRAL.md](./INDICE_CENTRAL.md)
2. Escolha um guia (rápido ou completo)
3. Siga passo a passo
4. Volte aqui se tiver dúvidas

---

✅ **Você tem tudo que precisa para sucesso!**

**Criado em:** Junho 2026  
**Versão:** 1.0

