package com.cafearomaesabor.CafeAromaESabor.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;

import com.cafearomaesabor.repository.MovimentacaoEstoqueRepository;
import com.cafearomaesabor.repository.ProdutoRepository;
import com.cafearomaesabor.model.MovimentacaoEstoque;
import com.cafearomaesabor.model.Produto;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class EstoqueController {

    @Autowired
    private MovimentacaoEstoqueRepository movimentacaoEstoqueRepository;

    @Autowired
    private ProdutoRepository produtoRepository;


    @GetMapping("/estoque")
    public String showEstoquePage(Model model) {
        // Buscar todas as movimentações de estoque do banco de dados
        model.addAttribute("movimentacoes", movimentacaoEstoqueRepository.findAll());
        // Buscar todos os produtos para o dropdown
        model.addAttribute("produtos", produtoRepository.findAll());
        return "html/estoque";
    }

    @PostMapping("/estoque/movimentacao")
    public String registrarMovimentacao(
            @RequestParam Long produtoId,
            @RequestParam String tipoMovimentacao,
            @RequestParam int quantidade,
            @RequestParam String data,
            Model model) {
        try {
            // Buscar o produto pelo ID
            Produto produto = produtoRepository.findById(produtoId)
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            // Criar nova movimentação
            MovimentacaoEstoque movimentacao = new MovimentacaoEstoque();
            movimentacao.setProduto(produto);
            movimentacao.setTipoMovimentacao(tipoMovimentacao.toUpperCase());
            movimentacao.setQuantidade(quantidade);

            // Converter string para LocalDateTime (formato: yyyy-MM-dd'T'HH:mm)
            DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
            movimentacao.setData(LocalDateTime.parse(data, formatter));

            // Atualizar quantidade do produto baseado no tipo de movimentação
            if ("ENTRADA".equalsIgnoreCase(tipoMovimentacao)) {
                produto.setQuantidade(produto.getQuantidade() + quantidade);
            } else if ("SAIDA".equalsIgnoreCase(tipoMovimentacao)) {
                if (produto.getQuantidade() >= quantidade) {
                    produto.setQuantidade(produto.getQuantidade() - quantidade);
                } else {
                    model.addAttribute("mensagem", "Quantidade insuficiente em estoque!");
                    model.addAttribute("tipo", "erro");
                    model.addAttribute("movimentacoes", movimentacaoEstoqueRepository.findAll());
                    model.addAttribute("produtos", produtoRepository.findAll());
                    return "html/estoque";
                }
            }

            // Salvar movimentação no banco de dados
            movimentacaoEstoqueRepository.save(movimentacao);

            // Atualizar quantidade do produto
            produtoRepository.save(produto);

            model.addAttribute("mensagem", "Movimentação registrada com sucesso!");
            model.addAttribute("tipo", "sucesso");
        } catch (Exception e) {
            model.addAttribute("mensagem", "Erro ao registrar movimentação: " + e.getMessage());
            model.addAttribute("tipo", "erro");
        }

        model.addAttribute("movimentacoes", movimentacaoEstoqueRepository.findAll());
        model.addAttribute("produtos", produtoRepository.findAll());
        return "html/estoque";
    }
}

