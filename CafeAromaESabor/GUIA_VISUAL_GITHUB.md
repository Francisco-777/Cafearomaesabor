# 👁️ GUIA VISUAL: Enviando Projeto para GitHub

Instruções COM CAPTURAS DE TELA (DESCRIÇÕES) para ajudar você visualmente.

---

## 🖼️ PASSO 1: Criar Repositório no GitHub

### Você vê isso? Clique aqui:

```
┌─────────────────────────────────────────────┐
│  GitHub.com - Você logado                   │
├─────────────────────────────────────────────┤
│  [+] ▼  [🔔] [💬] [👤] Seu-Nome             │
│          ▼                                  │
│      ┌──────────────────┐                   │
│      │ New repository   │  ← CLIQUE AQUI    │
│      └──────────────────┘                   │
└─────────────────────────────────────────────┘
```

---

## 🖼️ PASSO 2: Preencher Dados

### Formulário que você verá:

```
┌─────────────────────────────────────────────┐
│  Create a new repository                    │
├─────────────────────────────────────────────┤
│                                             │
│  Repository name*                           │
│  ┌──────────────────────────────────────┐   │
│  │ CafeAromaESabor                      │   │
│  └──────────────────────────────────────┘   │
│                                             │
│  Description                                │
│  ┌──────────────────────────────────────┐   │
│  │ Sistema de gestão de estoque para    │   │
│  │ cafeteria com Spring Boot            │   │
│  └──────────────────────────────────────┘   │
│                                             │
│  ◉ Public   ○ Private                       │
│                                             │
│  ☐ Initialize this repository with:         │
│    ☐ Add a README file                      │
│    ☐ Add .gitignore                         │
│    ☐ Choose a license                       │
│                                             │
│              [Create repository] ← CLIQUE   │
└─────────────────────────────────────────────┘
```

---

## 🖼️ PASSO 3: Após Criar - COPIE A URL

### Você verá esta tela:

```
┌─────────────────────────────────────────────┐
│  Quick setup — if you've done this kind...  │
├─────────────────────────────────────────────┤
│                                             │
│  ●● HTTPS  ○○ SSH  ○○ GitHub CLI            │
│                                             │
│  ┌──────────────────────────────────────┐   │
│  │ https://github.com/SEU-USUARIO/      │   │
│  │ CafeAromaESabor.git            [📋]  │   │
│  └──────────────────────────────────────┘   │
│   ↑ COPIE ESTA URL                          │
│                                             │
└─────────────────────────────────────────────┘
```

**Pressione Ctrl+C para copiar a URL**

---

## 🖼️ PASSO 4: Abrir IntelliJ IDEA

### Janela que você verá:

```
┌──────────────────────────────────────────────┐
│  IntelliJ IDEA - CafeAromaESabor       [_][◯][X]
├──────────────────────────────────────────────┤
│                                              │
│  Project Tree:                               │
│  ├─ CafeAromaESabor                          │
│  │  ├─ src                                   │
│  │  ├─ pom.xml                               │
│  │  ├─ target                                │
│  │  └─ run.bat                               │
│  │                                           │
│  │  (Editor area - seu código aqui)          │
│  │                                           │
│  Total: 4 files, 100 lines                   │
└──────────────────────────────────────────────┘
```

---

## 🖼️ PASSO 5: Ativar Git no IntelliJ

### Menu Superior - Clique em VCS:

```
┌────────────────────────────────┐
│ File | Edit | View | ...       │
│ VCS ← CLIQUE AQUI    | Tools   │
│       ▼                        │
│  ┌──────────────────────────┐  │
│  │ Enable Version Control   │  │
│  │ Integration...    ← AQUI  │  │
│  │                          │  │
│  │ Git                      │  │
│  │ GitHub                   │  │
│  │ Refresh                  │  │
│  └──────────────────────────┘  │
└────────────────────────────────┘
```

### Selecione Git:

```
┌─────────────────────────────────┐
│ Select a Version Control        │
├─────────────────────────────────┤
│                                 │
│ ○ Mercurial                     │
│ ● Git           ← SELECIONADO   │
│ ○ Subversion                    │
│                                 │
│        [OK] [Cancel]            │
└─────────────────────────────────┘
```

---

## 🖼️ PASSO 6: Fazer Commit

### Pressione Ctrl+K (ou VCS → Commit):

```
┌──────────────────────────────────┐
│  Commit Changes              [_][X]
├──────────────────────────────────┤
│                                  │
│  Files to Commit                 │
│  ☑ src/                          │
│  ☑ pom.xml                       │
│  ☑ mvnw                          │
│  ☑ .gitignore                    │
│  ☑ README.md                     │
│  ... mais arquivos ...           │
│                                  │
│  Commit Message:                 │
│  ┌────────────────────────────┐  │
│  │ Commit inicial: Adiciona   │  │
│  │ projeto Café Aroma e Sabor │  │
│  └────────────────────────────┘  │
│                                  │
│  [Commit] [Commit and Push]      │
│           ↑ CLIQUE AQUI          │
└──────────────────────────────────┘
```

---

## 🖼️ PASSO 7: Configurar Remote (se não fez commit+push)

### VCS → Git → Manage Remotes:

```
┌─────────────────────────────────────┐
│  Git Remotes                    [_][X]
├─────────────────────────────────────┤
│                                     │
│  ┌─────────────────────────────┐    │
│  │ (empty - no remotes added)  │    │
│  │                             │    │
│  │ Clique em [+] para adicionar │    │
│  └─────────────────────────────┘    │
│                                     │
│  [+] [-] [Edit]                     │
│   ↑ CLIQUE AQUI                     │
│                                     │
└─────────────────────────────────────┘
```

### Adicionar Remote:

```
┌──────────────────────────────────┐
│  Add Git Remote             [_][X]
├──────────────────────────────────┤
│                                  │
│  Name:                           │
│  ┌──────────────────────────┐    │
│  │ origin                   │    │
│  └──────────────────────────┘    │
│                                  │
│  URL:                            │
│  ┌──────────────────────────┐    │
│  │ https://github.com/seu-  │    │
│  │ usuario/CafeAromaESabor  │    │
│  │ .git                     │    │
│  └──────────────────────────┘    │
│                                  │
│        [OK] [Cancel]             │
└──────────────────────────────────┘
```

---

## 🖼️ PASSO 8: Fazer Push

### VCS → Git → Push (ou Ctrl+Shift+K):

```
┌──────────────────────────────────┐
│  Push Commits             [_][X]
├──────────────────────────────────┤
│                                  │
│  ✓ CafeAromaESabor               │
│    ├─ ✓ Commit inicial: Adiciona │
│    └─ origin/main                │
│                                  │
│  [Push]  ← CLIQUE AQUI           │
│                                  │
│  Output:                         │
│  Pushing to                      │
│  github.com/seu-usuario/...      │
│                                  │
│  ✓ Sucesso                       │
└──────────────────────────────────┘
```

---

## ✅ PASSO 9: Verificar no GitHub

### A tela que você verá no GitHub:

```
┌──────────────────────────────────────┐
│  github.com/seu-usuario/             │
│  CafeAromaESabor                      │
├──────────────────────────────────────┤
│                                      │
│  [Code] [Issues] [Pull requests] ... │
│                                      │
│  📦 < > Code ▼                       │
│  ┌──────────────────────────────┐    │
│  │ Commit inicial: Adiciona...  │    │
│  │ 2 arquivos alterados, 10+    │    │
│  │ def por francisco             │    │
│  └──────────────────────────────┘    │
│                                      │
│  src/                 [pasta]        │
│  pom.xml              📄             │
│  mvnw                 📄             │
│  README.md            📄             │
│  ... mais arquivos ...               │
│                                      │
│  ✅ SEU PROJETO ESTÁ AQUI!           │
└──────────────────────────────────────┘
```

---

## 🔄 PRÓXIMAS VEZES: Workflow de Atualização

### Se FEZ MUDANÇAS NO SEU CÓDIGO:

#### 1️⃣ Ver Status (Ctrl+Shift+9 no IntelliJ ou terminal):

```
C:\...CafeAromaESabor$ git status

On branch main
Your branch is up to date with 'origin/main'

Changes not staged for commit:
  (use "git add <file>..." to stage for commit)
        modified:   src/main/java/.../novaCaixa.java

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        src/nova-pasta/
```

#### 2️⃣ Adicionar Arquivos:

**Via Menu (Recomendado):**
```
VCS → Git → Add ← CLIQUE
```

**Via Terminal:**
```powershell
git add .
```

#### 3️⃣ Fazer Commit:

```
Pressione Ctrl+K

Escreva: "feat: Adiciona busca por categoria"

Clique: [Commit]
```

#### 4️⃣ Fazer Push:

```
VCS → Git → Push (ou Ctrl+Shift+K)

Clique: [Push]
```

---

## 🎨 DIAGRAMA DE FLUXO COMPLETO

```
START
  │
  ├─→ GitHub.com
  │   │
  │   ├─→ Create Repository ✅
  │   │
  │   └─→ COPIAR URL
  │
  ├─→ IntelliJ IDEA
  │   │
  │   ├─→ VCS → Enable Git ✅
  │   │
  │   ├─→ Ctrl+K (Commit)
  │   │   │
  │   │   ├─→ Selecionar Arquivos ✅
  │   │   │
  │   │   └─→ Escrever Mensagem ✅
  │   │
  │   ├─→ VCS → Git → Manage Remotes
  │   │   │
  │   │   └─→ Adicionar origin + URL ✅
  │   │
  │   └─→ Ctrl+Shift+K (Push) ✅
  │
  └─→ GitHub.com
      │
      └─→ VERIFICAR UPLOAD ✅

  ┌─────────────────┐
  │  🎉 SUCESSO! 🎉 │
  └─────────────────┘
```

---

## 🖱️ ATALHOS IMPORTANTES DO IntelliJ

| Atalho | O que Faz |
|--------|----------|
| **Ctrl+K** | Abre janela de Commit |
| **Ctrl+Shift+K** | Abre janela de Push |
| **Ctrl+Alt+A** | Adiciona arquivos ao Git |
| **Ctrl+Shift+9** | Abre Terminal |
| **Alt+9** | Abre aba Git |

---

## 📱 MOBILE/TABLET ?

Se estiver em tablet ou celular, você pode:

1. **GitHub Mobile App**: Baixe do App Store ou Google Play
2. **Pull/Push via app**: Faça upload/atualização pelo app
3. **Edite pelo GitHub.com**: Edite arquivos diretamente no browser

---

## ❌ ALGO DEU ERRADO?

### "Arquivo não aparece no GitHub"

```
✓ Verifique: git status
✓ Confirme: git remote -v
✓ Veja URL: Está correta?
✓ Tente: git push origin main -u
```

### "Erro de autenticação"

```
❌ Erro: Permission denied
✓ Solução: Use Personal Access Token em vez de senha
          https://github.com/settings/tokens
```

### "Remoto ainda não configurado"

```
Terminal:
git remote add origin https://github.com/seu-usuario/repo.git
git branch -M main
git push -u origin main
```

---

## 📚 LEGENDA VISUAL

```
✅  = Feito / Sucesso
❌  = Erro / Não fazer
◉   = Selecionado / Ativo
○   = Não selecionado
☑   = Marcado
☐   = Desmarcado
→   = Aponta para
▼   = Dropdown /Menu
├─  = Ramificação (árvore)
└─  = Fim da ramificação
```

---

## 🎯 CHECKLIST FINAL - MARQUE CONFORME FIZ:

- [ ] 1. Criei repositório no GitHub
- [ ] 2. Copiei a URL do repositório
- [ ] 3. Abri projeto no IntelliJ
- [ ] 4. Habilitei Git (VCS → Enable)
- [ ] 5. Fiz commit (Ctrl+K)
- [ ] 6. Adicionei remoto
- [ ] 7. Fiz push (Ctrl+Shift+K)
- [ ] 8. Verifiquei no GitHub.com
- [ ] 9. Arquivo README_COMPLETO.md no repositório
- [ ] 10. Descrição preenchida no GitHub

**RESULTADO: SEU PROJETO ESTÁ NO GITHUB! 🚀**

---

## 🎓 VERSÃO LONGO PRAZO (Repositório Ativo)

```
Semana 1:
  ├─ Commit: Adicionei novo controller
  ├─ Commit: Corrigi bug de login
  └─ Commit: Atualizei documentação

Semana 2:
  ├─ Commit: Nova feature de relatórios
  ├─ Commit: Melhorias de performance
  └─ Commit: Testes adicionados

Semana 3:
  └─ Commit: Release v0.1.0
```

---

**Criado em:** Junho 2026  
**Versão:** 1.0  
**Última atualização:** 2024

---

👉 **Próximo Passo:** Abra o GUIA_RAPIDO_GITHUB.md e comece agora! ⏱️

