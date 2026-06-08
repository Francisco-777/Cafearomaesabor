package com.cafearomaesabor.CafeAromaESabor.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;

import com.cafearomaesabor.repository.FuncionarioRepository;
import com.cafearomaesabor.model.Funcionario;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
public class FuncionariosController {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    // Listar todos os funcionários
    @GetMapping("/funcionarios")
    public String showFuncionariosPage(Model model) {
        try {
            model.addAttribute("funcionarios", funcionarioRepository.findAll());
            model.addAttribute("totalAtivos", funcionarioRepository.countByAtivoTrue());
        } catch (Exception e) {
            model.addAttribute("erro", "Erro ao carregar funcionários: " + e.getMessage());
        }
        return "html/funcionarios";
    }

    // Cadastrar novo funcionário
    @PostMapping("/funcionarios/cadastrar")
    public String cadastrarFuncionario(
            @RequestParam String nome,
            @RequestParam String cpf,
            @RequestParam String email,
            @RequestParam(required = false) String telefone,
            @RequestParam String cargo,
            @RequestParam Double salario,
            @RequestParam String dataContratacao,
            @RequestParam(required = false) String dataNascimento,
            @RequestParam(required = false) String endereco,
            @RequestParam(required = false) String bairro,
            @RequestParam(required = false) String cidade,
            @RequestParam(required = false) String estado,
            Model model) {
        try {
            // Verificar se CPF já existe
            if (funcionarioRepository.findByCpf(cpf).isPresent()) {
                model.addAttribute("mensagem", "CPF já cadastrado no sistema!");
                model.addAttribute("tipo", "erro");
                model.addAttribute("funcionarios", funcionarioRepository.findAll());
                return "html/funcionarios";
            }

            // Verificar se email já existe
            if (email != null && !email.isEmpty() && funcionarioRepository.findByEmail(email).isPresent()) {
                model.addAttribute("mensagem", "Email já cadastrado no sistema!");
                model.addAttribute("tipo", "erro");
                model.addAttribute("funcionarios", funcionarioRepository.findAll());
                return "html/funcionarios";
            }

            // Criar novo funcionário
            Funcionario funcionario = new Funcionario();
            funcionario.setNome(nome);
            funcionario.setCpf(cpf);
            funcionario.setEmail(email);
            funcionario.setTelefone(telefone);
            funcionario.setCargo(cargo);
            funcionario.setSalario(salario);

            // Converter string para LocalDate
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            funcionario.setDataContratacao(LocalDate.parse(dataContratacao, formatter));

            if (dataNascimento != null && !dataNascimento.isEmpty()) {
                funcionario.setDataNascimento(LocalDate.parse(dataNascimento, formatter));
            }

            funcionario.setEndereco(endereco);
            funcionario.setBairro(bairro);
            funcionario.setCidade(cidade);
            funcionario.setEstado(estado);
            funcionario.setAtivo(true);

            // Salvar no banco de dados
            funcionarioRepository.save(funcionario);

            model.addAttribute("mensagem", "Funcionário cadastrado com sucesso!");
            model.addAttribute("tipo", "sucesso");
        } catch (Exception e) {
            model.addAttribute("mensagem", "Erro ao cadastrar funcionário: " + e.getMessage());
            model.addAttribute("tipo", "erro");
        }

        model.addAttribute("funcionarios", funcionarioRepository.findAll());
        model.addAttribute("totalAtivos", funcionarioRepository.countByAtivoTrue());
        return "html/funcionarios";
    }

    // Atualizar funcionário
    @PostMapping("/funcionarios/atualizar")
    public String atualizarFuncionario(
            @RequestParam Long id,
            @RequestParam String nome,
            @RequestParam String cpf,
            @RequestParam String email,
            @RequestParam(required = false) String telefone,
            @RequestParam String cargo,
            @RequestParam Double salario,
            @RequestParam String dataContratacao,
            @RequestParam(required = false) String dataNascimento,
            @RequestParam(required = false) String endereco,
            @RequestParam(required = false) String bairro,
            @RequestParam(required = false) String cidade,
            @RequestParam(required = false) String estado,
            @RequestParam Boolean ativo,
            Model model) {
        try {
            // Buscar funcionário existente
            Funcionario funcionario = funcionarioRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

            // Verificar se outro funcionário tem mesmo CPF
            if (!funcionario.getCpf().equals(cpf) && funcionarioRepository.findByCpf(cpf).isPresent()) {
                model.addAttribute("mensagem", "CPF já está sendo usado por outro funcionário!");
                model.addAttribute("tipo", "erro");
                model.addAttribute("funcionarios", funcionarioRepository.findAll());
                return "html/funcionarios";
            }

            // Verificar se outro funcionário tem mesmo email
            if (email != null && !email.isEmpty() && !funcionario.getEmail().equals(email)
                    && funcionarioRepository.findByEmail(email).isPresent()) {
                model.addAttribute("mensagem", "Email já está sendo usado por outro funcionário!");
                model.addAttribute("tipo", "erro");
                model.addAttribute("funcionarios", funcionarioRepository.findAll());
                return "html/funcionarios";
            }

            // Atualizar dados
            funcionario.setNome(nome);
            funcionario.setCpf(cpf);
            funcionario.setEmail(email);
            funcionario.setTelefone(telefone);
            funcionario.setCargo(cargo);
            funcionario.setSalario(salario);
            funcionario.setAtivo(ativo);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            funcionario.setDataContratacao(LocalDate.parse(dataContratacao, formatter));

            if (dataNascimento != null && !dataNascimento.isEmpty()) {
                funcionario.setDataNascimento(LocalDate.parse(dataNascimento, formatter));
            }

            funcionario.setEndereco(endereco);
            funcionario.setBairro(bairro);
            funcionario.setCidade(cidade);
            funcionario.setEstado(estado);
            funcionario.setUpdatedAt(LocalDate.now());

            // Salvar alterações
            funcionarioRepository.save(funcionario);

            model.addAttribute("mensagem", "Funcionário atualizado com sucesso!");
            model.addAttribute("tipo", "sucesso");
        } catch (Exception e) {
            model.addAttribute("mensagem", "Erro ao atualizar funcionário: " + e.getMessage());
            model.addAttribute("tipo", "erro");
        }

        model.addAttribute("funcionarios", funcionarioRepository.findAll());
        model.addAttribute("totalAtivos", funcionarioRepository.countByAtivoTrue());
        return "html/funcionarios";
    }

    // Desativar/Ativar funcionário
    @PostMapping("/funcionarios/alterarStatus")
    public String alterarStatusFuncionario(
            @RequestParam Long id,
            @RequestParam Boolean ativo,
            Model model) {
        try {
            Funcionario funcionario = funcionarioRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

            funcionario.setAtivo(ativo);
            funcionario.setUpdatedAt(LocalDate.now());
            funcionarioRepository.save(funcionario);

            String statusMsg = ativo ? "ativado" : "desativado";
            model.addAttribute("mensagem", "Funcionário " + statusMsg + " com sucesso!");
            model.addAttribute("tipo", "sucesso");
        } catch (Exception e) {
            model.addAttribute("mensagem", "Erro ao alterar status: " + e.getMessage());
            model.addAttribute("tipo", "erro");
        }

        model.addAttribute("funcionarios", funcionarioRepository.findAll());
        model.addAttribute("totalAtivos", funcionarioRepository.countByAtivoTrue());
        return "html/funcionarios";
    }

    // Deletar funcionário
    @PostMapping("/funcionarios/deletar")
    public String deletarFuncionario(
            @RequestParam Long id,
            Model model) {
        try {
            if (funcionarioRepository.existsById(id)) {
                funcionarioRepository.deleteById(id);
                model.addAttribute("mensagem", "Funcionário deletado com sucesso!");
                model.addAttribute("tipo", "sucesso");
            } else {
                model.addAttribute("mensagem", "Funcionário não encontrado!");
                model.addAttribute("tipo", "erro");
            }
        } catch (Exception e) {
            model.addAttribute("mensagem", "Erro ao deletar funcionário: " + e.getMessage());
            model.addAttribute("tipo", "erro");
        }

        model.addAttribute("funcionarios", funcionarioRepository.findAll());
        model.addAttribute("totalAtivos", funcionarioRepository.countByAtivoTrue());
        return "html/funcionarios";
    }

    // Buscar funcionário por nome
    @GetMapping("/funcionarios/pesquisar")
    public String pesquisarFuncionario(
            @RequestParam String nome,
            Model model) {
        try {
            model.addAttribute("funcionarios", funcionarioRepository.findByNomeContainingIgnoreCase(nome));
            model.addAttribute("totalAtivos", funcionarioRepository.countByAtivoTrue());
        } catch (Exception e) {
            model.addAttribute("mensagem", "Erro ao buscar funcionários: " + e.getMessage());
            model.addAttribute("tipo", "erro");
        }

        return "html/funcionarios";
    }
}

