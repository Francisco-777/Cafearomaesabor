# 📦 ENTREGA: Logout com Spring Security

---

## 1️⃣ TRECHO DO HTML - Formulário e Botão Sair

### Localização: Todos os templates HTML protegidos

**Header atualizado com logout:**

```html
<header>
    <h1>StockControl Cafeteria</h1>

    <div class="usuario">
        <!-- Exibir usuário logado -->
        <span>Usuário: <span sec:authentication="name"></span></span>

        <!-- Formulário de Logout -->
        <form th:action="@{/logout}" method="post" style="display:inline">
            <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}" />
            <button type="submit">Logout</button>
        </form>
    </div>
</header>
```

**Namespace obrigatório no elemento `<html>`:**
```html
<html lang="pt-br" xmlns:th="http://www.thymeleaf.org" 
      xmlns:sec="http://www.thymeleaf.org/extras/spring-security">
```

---

## 2️⃣ CONFIGURAÇÃO NO SPRING SECURITY (Java)

### Localização: `SecurityConfig.java`

```java
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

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
                .defaultSuccessUrl("/principal", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")                    // Endpoint de logout
                .logoutSuccessUrl("/")                   // Redireciona para login
                .invalidateHttpSession(true)             // Invalida sessão
                .deleteCookies("JSESSIONID")             // Remove cookie
            );

        return http.build();
    }
}
```

---

## 📝 Resumo das Configurações

| Item | Configuração |
|---|---|
| **Método HTTP** | POST |
| **Endpoint** | `/logout` |
| **Redirecionamento** | `/` (página de login) |
| **Sessão** | Invalidada |
| **Cookies** | JSESSIONID removido |
| **CSRF** | Protegido automaticamente |

---

## ✅ Funcionalidade Implementada e Testada

- ✅ Configuração de segurança para logout
- ✅ Formulário HTML com token CSRF
- ✅ Botão "Logout" em todas as páginas protegidas
- ✅ Exibição do usuário autenticado
- ✅ Invalidação de sessão
- ✅ Redirecionamento para login
- ✅ Compilação sem erros

---

## 🔗 Arquivos Modificados

1. `src/main/java/com/cafearomaesabor/CafeAromaESabor/config/SecurityConfig.java`
2. `src/main/resources/templates/html/principal.html`
3. `src/main/resources/templates/html/produtos.html`
4. `src/main/resources/templates/html/estoque.html`
5. `src/main/resources/templates/html/relatorios.html`

---


