package com.cafearomaesabor.CafeAromaESabor.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;

import com.cafearomaesabor.repository.ProdutoRepository;
import com.cafearomaesabor.model.Produto;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
public class ProdutosController {

    @Autowired
    private ProdutoRepository produtoRepository;


    @GetMapping("/produtos")
    public String showProdutosPage(Model model) {
        // Buscar lista de todos os produtos do banco de dados
        model.addAttribute("produtos", produtoRepository.findAll());
        return "html/produtos";
    }

    @PostMapping("/produtos/cadastrar")
    public String cadastrarProduto(
            @RequestParam String codigo,
            @RequestParam String nome,
            @RequestParam String descricao,
            @RequestParam int estoqueMinimo,
            @RequestParam String lote,
            @RequestParam String validade,
            @RequestParam int quantidade,
            Model model) {
        try {
            // Criar novo produto
            Produto produto = new Produto();
            produto.setCodigo(codigo);
            produto.setNome(nome);
            produto.setDescricao(descricao);
            produto.setEstoqueMinimo(estoqueMinimo);
            produto.setLote(lote);

            // Converter string para LocalDate (formato: yyyy-MM-dd)
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            produto.setValidade(LocalDate.parse(validade, formatter));

            produto.setQuantidade(quantidade);

            // Salvar no banco de dados
            produtoRepository.save(produto);

            model.addAttribute("mensagem", "Produto cadastrado com sucesso!");
            model.addAttribute("tipo", "sucesso");
        } catch (Exception e) {
            model.addAttribute("mensagem", "Erro ao cadastrar produto: " + e.getMessage());
            model.addAttribute("tipo", "erro");
        }

        model.addAttribute("produtos", produtoRepository.findAll());
        return "html/produtos";
    }

    @PostMapping("/produtos/atualizar")
    public String atualizarProduto(
            @RequestParam Long id,
            @RequestParam String codigo,
            @RequestParam String nome,
            @RequestParam String descricao,
            @RequestParam int estoqueMinimo,
            @RequestParam String lote,
            @RequestParam String validade,
            @RequestParam int quantidade,
            Model model) {
        try {
            // Buscar produto existente
            Produto produto = produtoRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            // Atualizar dados
            produto.setCodigo(codigo);
            produto.setNome(nome);
            produto.setDescricao(descricao);
            produto.setEstoqueMinimo(estoqueMinimo);
            produto.setLote(lote);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            produto.setValidade(LocalDate.parse(validade, formatter));

            produto.setQuantidade(quantidade);

            // Salvar alterações
            produtoRepository.save(produto);

            model.addAttribute("mensagem", "Produto atualizado com sucesso!");
            model.addAttribute("tipo", "sucesso");
        } catch (Exception e) {
            model.addAttribute("mensagem", "Erro ao atualizar produto: " + e.getMessage());
            model.addAttribute("tipo", "erro");
        }

        model.addAttribute("produtos", produtoRepository.findAll());
        return "html/produtos";
    }

    @PostMapping("/produtos/excluir")
    public String excluirProduto(
            @RequestParam Long id,
            Model model) {
        try {
            // Verificar se produto existe
            if (produtoRepository.existsById(id)) {
                produtoRepository.deleteById(id);
                model.addAttribute("mensagem", "Produto excluído com sucesso!");
                model.addAttribute("tipo", "sucesso");
            } else {
                model.addAttribute("mensagem", "Produto não encontrado!");
                model.addAttribute("tipo", "erro");
            }
        } catch (Exception e) {
            model.addAttribute("mensagem", "Erro ao excluir produto: " + e.getMessage());
            model.addAttribute("tipo", "erro");
        }

        model.addAttribute("produtos", produtoRepository.findAll());
        return "html/produtos";
    }

    @GetMapping("/produtos/pesquisar")
    public String pesquisarProduto(
            @RequestParam String nome,
            Model model) {
        try {
            // Buscar produtos por nome (insensível a maiúsculas/minúsculas)
            model.addAttribute("produtos", produtoRepository.findByNomeContainingIgnoreCase(nome));
            model.addAttribute("mensagem", "Busca realizada com sucesso!");
        } catch (Exception e) {
            model.addAttribute("mensagem", "Erro ao buscar produtos: " + e.getMessage());
            model.addAttribute("tipo", "erro");
        }

        return "html/produtos";
    }
}

