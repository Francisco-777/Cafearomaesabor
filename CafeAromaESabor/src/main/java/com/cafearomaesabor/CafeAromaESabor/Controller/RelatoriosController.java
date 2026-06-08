package com.cafearomaesabor.CafeAromaESabor.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;

import com.cafearomaesabor.repository.MovimentacaoEstoqueRepository;
import com.cafearomaesabor.repository.ProdutoRepository;
import com.cafearomaesabor.model.Produto;
import com.cafearomaesabor.model.MovimentacaoEstoque;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@Controller
public class RelatoriosController {

    @Autowired
    private MovimentacaoEstoqueRepository movimentacaoEstoqueRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping("/relatorios")
    public String showRelatoriosPage(Model model) {
        try {
            // Buscar todos os produtos
            List<Produto> produtos = produtoRepository.findAll();

            // Buscar todas as movimentações
            List<MovimentacaoEstoque> movimentacoes = movimentacaoEstoqueRepository.findAll();

            // Calcular estatísticas gerais
            Map<String, Object> estatisticas = new HashMap<>();
            estatisticas.put("totalProdutos", produtos.size());

            // Quantidade total em estoque
            int quantidadeTotalEstoque = produtos.stream()
                    .mapToInt(p -> p.getQuantidade() != null ? p.getQuantidade() : 0)
                    .sum();
            estatisticas.put("quantidadeTotalEstoque", quantidadeTotalEstoque);

            // Produtos com estoque baixo (abaixo do mínimo)
            long produtosEstoqueBaixo = produtos.stream()
                    .filter(p -> (p.getQuantidade() != null ? p.getQuantidade() : 0) <
                                 (p.getEstoqueMinimo() != null ? p.getEstoqueMinimo() : 0))
                    .count();
            estatisticas.put("produtosEstoqueBaixo", produtosEstoqueBaixo);

            // Contar entradas e saídas
            long totalEntradas = movimentacoes.stream()
                    .filter(m -> "ENTRADA".equalsIgnoreCase(m.getTipoMovimentacao()))
                    .count();
            long totalSaidas = movimentacoes.stream()
                    .filter(m -> "SAIDA".equalsIgnoreCase(m.getTipoMovimentacao()))
                    .count();

            estatisticas.put("totalEntradas", totalEntradas);
            estatisticas.put("totalSaidas", totalSaidas);
            estatisticas.put("totalMovimentacoes", movimentacoes.size());

            // Adicionar ao modelo
            model.addAttribute("estatisticas", estatisticas);
            model.addAttribute("produtos", produtos);
            model.addAttribute("movimentacoes", movimentacoes);

        } catch (Exception e) {
            model.addAttribute("erro", "Erro ao carregar relatórios: " + e.getMessage());
        }

        return "html/relatorios";
    }
}

