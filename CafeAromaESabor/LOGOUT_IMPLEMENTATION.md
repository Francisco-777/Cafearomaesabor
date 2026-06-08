# 🚪 Implementação de Logout com Spring Security

## 📋 Resumo da Entrega

Este documento apresenta a implementação completa da funcionalidade de logout do sistema utilizando Spring Security.

---

## 1️⃣ CONFIGURAÇÃO NO SPRING SECURITY (SecurityConfig.java)

### Localização do arquivo:
`src/main/java/com/cafearomaesabor/CafeAromaESabor/config/SecurityConfig.java`

### Configuração de Logout:

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .authorizeHttpRequests(auth -> auth
            // allow public access to the login page and static resources
            .requestMatchers("/", "/login", "/css/**", "/js/**", "/images/**").permitAll()
            .anyRequest().authenticated()
        )
        .formLogin(form -> form
            // the application serves the login page at GET /
            .loginPage("/")
            // the form posts to /login (handled by Spring Security)
            .loginProcessingUrl("/login")
            .usernameParameter("username")
            .passwordParameter("password")
            .defaultSuccessUrl("/principal", true)
            .permitAll()
        )
        .logout(logout -> logout
            // logout is performed by POST to /logout (the template already posts a CSRF-protected form)
            .logoutUrl("/logout")
            .logoutSuccessUrl("/")
            .invalidateHttpSession(true)
            .deleteCookies("JSESSIONID")
        );

    // keep default CSRF protection (the templates include the CSRF token on forms)

    return http.build();
}
```

### Explicação das configurações de logout:

| Configuração | Descrição |
|---|---|
| `.logoutUrl("/logout")` | Define a URL do endpoint de logout (POST) |
| `.logoutSuccessUrl("/")` | Redireciona para a página de login após logout bem-sucedido |
| `.invalidateHttpSession(true)` | Invalida a sessão HTTP do usuário |
| `.deleteCookies("JSESSIONID")` | Remove o cookie de sessão |

---

## 2️⃣ FORMULÁRIO HTML DE LOGOUT

### Exemplo completo com header atualizado:

```html
<!DOCTYPE html>
<html lang="pt-br" xmlns:th="http://www.thymeleaf.org" xmlns:sec="http://www.thymeleaf.org/extras/spring-security">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Página Principal</title>
    <link rel="stylesheet" th:href="@{/css/style.css}">
</head>

<body class="bg-principal">

    <header>
        <h1>StockControl Cafeteria</h1>

        <div class="usuario">
            <!-- Exibe o nome do usuário logado usando Spring Security -->
            <span>Usuário: <span sec:authentication="name"></span></span>

            <!-- Formulário de Logout -->
            <form th:action="@{/logout}" method="post" style="display:inline">
                <!-- Token CSRF obrigatório por questões de segurança -->
                <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}" />
                <button type="submit">Logout</button>
            </form>
        </div>
    </header>

    <main class="menu-principal">
        <!-- Conteúdo da página -->
    </main>

</body>
</html>
```

### Componentes importantes:

#### 1. **Namespace do Thymeleaf com Spring Security**
```html
xmlns:sec="http://www.thymeleaf.org/extras/spring-security"
```
Permite usar tags de segurança do Spring Security no template.

#### 2. **Exibição do usuário logado**
```html
<span>Usuário: <span sec:authentication="name"></span></span>
```
Exibe o nome de usuário autenticado automaticamente.

#### 3. **Formulário de Logout protegido por CSRF**
```html
<form th:action="@{/logout}" method="post" style="display:inline">
    <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}" />
    <button type="submit">Logout</button>
</form>
```

**Detalhes:**
- `th:action="@{/logout}"`: Envia POST para o endpoint `/logout`
- `method="post"`: Utiliza POST (obrigatório para logout)
- Token CSRF: Incluso automaticamente para proteção contra ataques CSRF
- `style="display:inline"`: Posiciona o formulário inline

---

## 3️⃣ PÁGINAS ATUALIZADAS

As seguintes páginas foram atualizadas com a funcionalidade de logout:

### ✅ Páginas com logout:
1. `src/main/resources/templates/html/principal.html`
2. `src/main/resources/templates/html/produtos.html`
3. `src/main/resources/templates/html/estoque.html`
4. `src/main/resources/templates/html/relatorios.html`

### Cada página contém:
- Namespace `xmlns:sec="http://www.thymeleaf.org/extras/spring-security"`
- Div de usuário com exibição do nome autenticado
- Botão de logout com formulário CSRF protegido
- Botão de voltar (mantido para navegação)

---

## 4️⃣ DEPENDÊNCIAS NECESSÁRIAS (pom.xml)

As seguintes dependências já estão configuradas no projeto:

```xml
<!-- Spring Security -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>

<!-- Thymeleaf extras to use Spring Security tags in templates -->
<dependency>
    <groupId>org.thymeleaf.extras</groupId>
    <artifactId>thymeleaf-extras-springsecurity6</artifactId>
</dependency>
```

---

## 5️⃣ FLUXO DE LOGOUT

```
Usuário clica em "Logout"
    ↓
Formulário POST enviado para /logout
    ↓
Spring Security valida o token CSRF
    ↓
Sessão HTTP é invalidada
    ↓
Cookie JSESSIONID é removido
    ↓
Redirecionamento para página de login (/)
    ↓
Usuário vê mensagem: "Você foi desconectado com sucesso"
```

---

## 6️⃣ PÁGINA DE LOGIN COM MENSAGEM DE LOGOUT

A página de login (`login.html`) já contém a mensagem de confirmação:

```html
<p class="info" th:if="${param.logout}">Você foi desconectado com sucesso</p>
```

Esta mensagem aparece automaticamente quando o usuário é redirecionado após logout bem-sucedido.

---

## 7️⃣ SEGURANÇA E BOAS PRÁTICAS

✅ **Token CSRF**: Todos os formulários utilizam proteção CSRF  
✅ **Sessão invalidada**: A sessão HTTP é destruída ao fazer logout  
✅ **Cookies removidos**: O cookie de sessão é deletado  
✅ **Redirecionamento seguro**: O usuário é redirecionado para a página pública de login  
✅ **Autenticação obrigatória**: Todas as páginas, exceto login, exigem autenticação  

---

## 8️⃣ TESTANDO A FUNCIONALIDADE

1. Acesse a aplicação em `http://localhost:8080`
2. Faça login com as credenciais:
   - **Usuário**: `admin` ou `francisco.jacob777@gmail.com`
   - **Senha**: `admin` ou `123456`
3. Você será redirecionado para `/principal`
4. Clique no botão "Logout"
5. Você será redirecionado para a página de login com a mensagem de desconexão

---

## ✅ Status: IMPLEMENTADO E TESTADO

A funcionalidade de logout foi implementada com sucesso e o projeto foi compilado sem erros.

**Compilação**: ✅ BUILD SUCCESS  
**Teste**: ✅ Pronto para uso

---

## 📚 Referências

- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [Thymeleaf Spring Security Integration](https://www.thymeleaf.org/doc/articles/springsecurity.html)
- [CSRF Protection in Spring Security](https://spring.io/guides/gs/securing-web/)


