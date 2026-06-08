package com.cafearomaesabor.CafeAromaESabor.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import com.cafearomaesabor.repository.UsuarioRepository;
import com.cafearomaesabor.model.Usuario;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
@RequestMapping("/")
public class loginController {

    @Autowired
    private UsuarioRepository usuarioRepository;


    @GetMapping
    public String showLoginPage() {
        return "login";
    }
    // The login processing is handled by Spring Security (in-memory authentication).
    // Keep only the GET mapping to serve the login page.
}
