# ⚡ Guia Rápido: GitHub + IntelliJ IDEA (5 Minutos)

Um guia prático e direto para enviar seu projeto ao GitHub.

---

## 🎯 Resumo Executivo

Siga estes 7 passos para ter seu projeto no GitHub:

### **PASSO 1: Criar Repositório no GitHub** (1 min)
```
1. Vá para github.com
2. Clique no + (canto superior direito)
3. Selecione "New repository"
4. Nome: CafeAromaESabor
5. Descrição: Sistema de gestão de estoque
6. Selecione "Public"
7. NÃO selecione "Add README", "Add .gitignore" ou "Add license"
8. Clique em "Create repository"
9. COPIE A URL (HTTPS ou SSH)
```

---

### **PASSO 2: Configurar Git no PC** (1 min)
Abra PowerShell e execute:

```powershell
# Configure seus dados
git config --global user.name "Seu Nome"
git config --global user.email "seu.email@example.com"

# Verifique
git --version
```

---

### **PASSO 3: Abrir Projeto no IntelliJ IDEA** (30 seg)

1. Abra seu projeto **CafeAromaESabor** no IntelliJ
2. Aguarde carregar completamente

---

### **PASSO 4: Ativar Git no Projeto** (1 min)

Vá ao menu: **VCS** → **Enable Version Control Integration** → Selecione **Git**

---

### **PASSO 5: Fazer Commit Inicial** (1 min)

**Opção A: Via Menu (Recomendado)**
```
1. Pressione Ctrl + K
2. Verifique os arquivos a serem adicionados
3. Escreva na mensagem: "Commit inicial: Adiciona projeto"
4. Clique em "Commit"
```

**Opção B: Via Terminal**
```powershell
cd C:\Users\TIDEV41\Documents\Francisco\terceirosemestre\CafeAromaESabor
git add .
git commit -m "Commit inicial: Adiciona projeto"
```

---

### **PASSO 6: Conectar ao GitHub** (30 seg)

**Opção A: Via Menu**
```
1. VCS → Git → Manage Remotes
2. Clique em +
3. Nome: origin
4. URL: (cole a URL do GitHub)
5. OK
```

**Opção B: Via Terminal**
```powershell
git remote add origin https://github.com/seu-usuario/CafeAromaESabor.git
```

---

### **PASSO 7: Fazer Push** (1 min)

**Opção A: Via Menu**
```
1. VCS → Git → Push
2. Verifique: origin/main
3. Clique em "Push"
```

**Opção B: Via Terminal**
```powershell
git branch -M main
git push -u origin main
```

---

## ✅ Verificar se Funcionou

Vá para: `https://github.com/seu-usuario/CafeAromaESabor`

Você deve ver:
- ✅ Linha de comando de upload
- ✅ Seus arquivos (src/, pom.xml, etc.)
- ✅ Mensagem de commit

---

## 🔄 Próximas Vezes (Atualizar Projeto)

```powershell
# Fazer suas mudanças no código...

# Adicionar mudanças
git add .

# Fazer commit
git commit -m "Descrição clara da mudança"

# Fazer push
git push origin main
```

Ou no IntelliJ: **Ctrl + K** → Escrever mensagem → **Commit and Push**

---

## 🎯 Atalhos Importantes no IntelliJ

| Atalho | Ação |
|--------|------|
| **Ctrl + K** | Abrir janela de commit |
| **Ctrl + Shift + K** | Abrir janela de push |
| **Ctrl + Alt + A** | Adicionar arquivos ao Git |
| **VCS → Git** | Menu Git |

---

## ❌ Se Algo Der Errado

### "Permission denied"
```powershell
# Se usar SSH, teste:
ssh -T git@github.com
```

### "Authentication failed"
1. Crie um Token no GitHub: [https://github.com/settings/tokens](https://github.com/settings/tokens)
2. Use como senha

### Não consigo encontrar o menu VCS?
Menu superior do IntelliJ → **VCS** (se estiver em Windows/Linux)

---

## 📊 Fluxo Visual

```
1. Crie repo no GitHub ────────┐
                               ├─→ 2. Configure Git
3. Abra projeto no IntelliJ ───┤
                               ├─→ 4. Faça commit (git add + git commit)
                               │
                               └─→ 5. Faça push (git push)
                                      ↓
                                   GitHub! ✨
```

---

## 🎓 O que Fazer Depois?

1. ✅ Atualize o README.md na página do repositório
2. ✅ Compartilhe o link: `https://github.com/seu-usuario/CafeAromaESabor`
3. ✅ Sempre que fizer mudanças: `git add . → git commit → git push`
4. ✅ Use Issues no GitHub para rastreamento de features

---

**Dúvidas? Consulte o GUIA_GITHUB_INTELLIJ.md para mais detalhes!**

---

**Tempo total esperado: 5-10 minutos** ⏱️

