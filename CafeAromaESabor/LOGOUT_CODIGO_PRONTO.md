# 🔄 LOGOUT - CÓDIGO PRONTO PARA COPIAR

Este arquivo contém todos os trechos de código necessários para implementar logout em qualquer página HTML.

---

## 1️⃣ IMPORTAR NAMESPACE NO ARQUIVO HTML

**Coloque EXATAMENTE assim no elemento `<html>`:**

```html
<html lang="pt-br" 
      xmlns:th="http://www.thymeleaf.org" 
      xmlns:sec="http://www.thymeleaf.org/extras/spring-security">
```

### Explicação:
- `xmlns:th="..."` - Ativa Thymeleaf
- `xmlns:sec="..."` - Ativa Spring Security no Thymeleaf

---

## 2️⃣ ADICIONAR NO HEADER DA PÁGINA

**Cole dentro da tag `<header>`:**

```html
<div class="usuario">
    <span>Usuário: <span sec:authentication="name"></span></span>

    <form th:action="@{/logout}" method="post" style="display:inline">
        <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}" />
        <button type="submit">Logout</button>
    </form>
</div>
```

### Se quiser manter o botão "Voltar" também:

```html
<div class="usuario">
    <span>Usuário: <span sec:authentication="name"></span></span>

    <form th:action="@{/logout}" method="post" style="display:inline">
        <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}" />
        <button type="submit">Logout</button>
    </form>

    <a th:href="@{/principal}" style="display:inline">
        <button>Voltar</button>
    </a>
</div>
```

---

## 3️⃣ CONFIGURAÇÃO NO SECURITYCONFIG.JAVA

**Cole DENTRO do método `filterChain(HttpSecurity http)`:**

```java
.logout(logout -> logout
    .logoutUrl("/logout")              // URL que processa o logout
    .logoutSuccessUrl("/")             // Redireciona para login após logout
    .invalidateHttpSession(true)       // Destroi a sessão
    .deleteCookies("JSESSIONID")       // Remove o cookie de sessão
)
```

### Exemplo completo do método:

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/", "/login", "/css/**", "/js/**", "/images/**").permitAll()
            .anyRequest().authenticated()
        )
        .formLogin(form -> form
            .loginPage("/")
            .loginProcessingUrl("/login")
            .usernameParameter("username")
            .passwordParameter("password")
            .defaultSuccessUrl("/principal", true)
            .permitAll()
        )
        .logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/")
            .invalidateHttpSession(true)
            .deleteCookies("JSESSIONID")
        );

    return http.build();
}
```

---

## 4️⃣ MENSAGEM DE LOGOUT NA PÁGINA DE LOGIN

**Já está implementada em `login.html`:**

```html
<p class="info" th:if="${param.logout}">Você foi desconectado com sucesso</p>
```

Esta mensagem aparece automaticamente quando redireciona após logout.

---

## 5️⃣ ARQUIVO HTML COMPLETO - EXEMPLO

**Exemplo completo de um documento HTML com logout:**

```html
<!DOCTYPE html>
<html lang="pt-br" 
      xmlns:th="http://www.thymeleaf.org" 
      xmlns:sec="http://www.thymeleaf.org/extras/spring-security">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Página do Sistema</title>
    <link rel="stylesheet" th:href="@{/css/style.css}">
</head>

<body>

    <header>
        <h1>Minha Página</h1>

        <!-- BLOCO DE LOGOUT -->
        <div class="usuario">
            <span>Usuário: <span sec:authentication="name"></span></span>

            <form th:action="@{/logout}" method="post" style="display:inline">
                <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}" />
                <button type="submit">Logout</button>
            </form>
        </div>
        <!-- FIM DO BLOCO DE LOGOUT -->

    </header>

    <main>
        <h2>Conteúdo da página aqui</h2>
        <!-- Seu conteúdo -->
    </main>

</body>
</html>
```

---

## 🔍 COMPONENTES DO FORMULÁRIO DE LOGOUT

### 1. **O Formulário**
```html
<form th:action="@{/logout}" method="post" style="display:inline">
```
- `th:action="@{/logout}"` → Envia para `/logout`
- `method="post"` → Usa POST (obrigatório por segurança)
- `style="display:inline"` → Mantém na mesma linha do texto

### 2. **Token CSRF (OBRIGATÓRIO)**
```html
<input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}" />
```
- Proteção contra ataques CSRF
- Spring valida automaticamente
- `${_csrf.parameterName}` → Nome do parâmetro (geralmente "_csrf")
- `${_csrf.token}` → Token gerado pelo Spring Security

### 3. **Botão de Submit**
```html
<button type="submit">Logout</button>
```
- `type="submit"` → Envia o formulário

### 4. **Exibir Usuário Autenticado**
```html
<span sec:authentication="name"></span>
```
- Mostra o nome do usuário logado
- `sec:authentication="name"` → Principal do Spring Security
- Outras opções: `principal`, `credentials`, `authorities`, etc.

---

## ❌ ERROS COMUNS

### ❌ Erro 1: Falta de namespace
```html
<!-- ❌ ERRADO -->
<html lang="pt-br" xmlns:th="http://www.thymeleaf.org">

<!-- ✅ CORRETO -->
<html lang="pt-br" 
      xmlns:th="http://www.thymeleaf.org" 
      xmlns:sec="http://www.thymeleaf.org/extras/spring-security">
```

### ❌ Erro 2: Usar GET em vez de POST
```html
<!-- ❌ ERRADO -->
<form th:action="@{/logout}" method="get">

<!-- ✅ CORRETO -->
<form th:action="@{/logout}" method="post">
```

### ❌ Erro 3: Esquecer o token CSRF
```html
<!-- ❌ ERRADO (não vai funcionar) -->
<form th:action="@{/logout}" method="post">
    <button type="submit">Logout</button>
</form>

<!-- ✅ CORRETO -->
<form th:action="@{/logout}" method="post">
    <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}" />
    <button type="submit">Logout</button>
</form>
```

### ❌ Erro 4: Usar URL `/logout` sem POST
```html
<!-- ❌ ERRADO -->
<a href="/logout">Logout</a>

<!-- ✅ CORRETO -->
<form th:action="@{/logout}" method="post">
    <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}" />
    <button type="submit">Logout</button>
</form>
```

### ❌ Erro 5: Esquecer a configuração em SecurityConfig
```java
// ❌ ERRADO (sem logout configurado)
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.authorizeHttpRequests(...).formLogin(...);
    return http.build();
}

// ✅ CORRETO
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .authorizeHttpRequests(...)
        .formLogin(...)
        .logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/")
            .invalidateHttpSession(true)
            .deleteCookies("JSESSIONID")
        );
    return http.build();
}
```

---

## 🧪 TESTE RÁPIDO

### Passo 1: Verify no SecurityConfig
```bash
# Verifique se tem .logout() em SecurityConfig.java
grep -n "logout" src/main/java/com/cafearomaesabor/CafeAromaESabor/config/SecurityConfig.java
```

### Passo 2: Verify no template HTML
```bash
# Verifique se tem xmlns:sec no template
grep -n "xmlns:sec" src/main/resources/templates/html/principal.html

# Verifique se tem o formulário de logout
grep -n "th:action.*logout" src/main/resources/templates/html/principal.html
```

### Passo 3: Compilar
```bash
./mvnw.cmd clean compile
```

### Passo 4: Executar
```bash
./mvnw.cmd spring-boot:run
```

### Passo 5: Testar no navegador
1. Acesse `http://localhost:8080`
2. Faça login
3. Clique em "Logout"
4. Veja a mensagem de sucesso
5. Tente acessar uma página protegida

---

## 📚 ATRIBUTOS DE AUTENTICAÇÃO DISPONÍVEIS

Você pode usar no Thymeleaf:

```html
<!-- Nome do usuário -->
<span sec:authentication="name"></span>

<!-- Todas as autoridades/roles -->
<span sec:authentication="authorities"></span>

<!-- Principal (objeto do usuário) -->
<span sec:authentication="principal"></span>

<!-- Credenciais -->
<span sec:authentication="credentials"></span>

<!-- Detalhes -->
<span sec:authentication="details"></span>
```

---

## 🔐 VARIÁVEIS CSRF DISPONÍVEIS

```html
<!-- Nome do parâmetro CSRF (geralmente "_csrf") -->
${_csrf.parameterName}

<!-- Valor do token CSRF -->
${_csrf.token}

<!-- Nome do header CSRF -->
${_csrf.headerName}
```

---

## ✅ CHECKLIST DE IMPLEMENTAÇÃO

- [ ] Namespace `xmlns:sec` adicionado ao HTML
- [ ] Formulário POST para `/logout` adicionado
- [ ] Token CSRF incluído no formulário
- [ ] Exibição de usuário com `sec:authentication="name"`
- [ ] SecurityConfig contém `.logout()` configurado
- [ ] `.logoutUrl("/logout")` definido
- [ ] `.logoutSuccessUrl("/")` definido
- [ ] `.invalidateHttpSession(true)` definido
- [ ] `.deleteCookies("JSESSIONID")` definido
- [ ] Projeto compilado sem erros
- [ ] Testado no navegador com sucesso

---

## 📞 REFERÊNCIA RÁPIDA

| Conceito | Arquivo | Linha | Código |
|----------|---------|-------|--------|
| Namespace | *.html | `<html>` | `xmlns:sec="..."` |
| Configuração Logout | SecurityConfig.java | `filterChain()` | `.logout(logout -> ...)` |
| Formulário | *.html | `<form>` | `th:action="@{/logout}"` |
| Token CSRF | *.html | `<input>` | `th:name="${_csrf.parameterName}"` |
| Usuário | *.html | `<span>` | `sec:authentication="name"` |

---

**Última atualização**: 01/06/2026  
**Status**: ✅ Pronto para produção  
**Versão**: 1.0  


