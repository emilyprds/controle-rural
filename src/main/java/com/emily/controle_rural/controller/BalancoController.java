package com.emily.controle_rural.controller;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.emily.controle_rural.dto.MovimentacaoDTO;
import com.emily.controle_rural.model.Entradas;
import com.emily.controle_rural.model.Funcionarios;
import com.emily.controle_rural.model.Manutencoes;
import com.emily.controle_rural.model.Produtos;
import com.emily.controle_rural.repository.EntradaRepository;
import com.emily.controle_rural.repository.FuncionarioRepository;
import com.emily.controle_rural.repository.ManutencoesRepository;
import com.emily.controle_rural.repository.ProdutoRepository;

@Controller
public class BalancoController {

    @Autowired
    private EntradaRepository entradaRepository;
    @Autowired
    private ProdutoRepository produtoRepository;
    @Autowired
    private ManutencoesRepository manutencoesRepository;
    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @GetMapping("/balanco")
    public String filtrarBalanco(
            @RequestParam(value = "mes", required = false) Integer mes,
            @RequestParam(value = "ano", required = false) Integer ano,
            Model model) {

        int anoBusca = (ano != null) ? ano : LocalDate.now().getYear();
        int mesBusca = (mes != null) ? mes : 0;

        LocalDate dataInicio;
        LocalDate dataFim;

        if (mesBusca > 0) {
            dataInicio = LocalDate.of(anoBusca, mesBusca, 1);
            dataFim = dataInicio.with(TemporalAdjusters.lastDayOfMonth());
        } else {
            dataInicio = LocalDate.of(anoBusca, 1, 1);
            dataFim = LocalDate.of(anoBusca, 12, 31);
        }

        // Busca e Soma Entradas
        List<Entradas> entradas = entradaRepository.findByDataEntradaBetween(dataInicio, dataFim);
        double totalEntradas = entradas.stream().mapToDouble(Entradas::getValorEntrada).sum();

        // Busca e Soma todos os tipos de Gastos
        List<Produtos> produtos = produtoRepository.findByDataProdutoBetween(dataInicio, dataFim);
        double gastoProdutos = produtos.stream().mapToDouble(Produtos::getValorProduto).sum();

        List<Manutencoes> manutencoes = manutencoesRepository.findByDataManutencaoBetween(dataInicio, dataFim);
        double gastoManutencoes = manutencoes.stream().mapToDouble(Manutencoes::getValorManutencao).sum();

        List<Funcionarios> funcionarios = funcionarioRepository.findByDataAtualBetween(dataInicio, dataFim);
        double gastoFuncionarios = funcionarios.stream().mapToDouble(Funcionarios::getSalarioFuncionario).sum();

        double totalSaidas = gastoProdutos + gastoManutencoes + gastoFuncionarios;
        double saldo = totalEntradas - totalSaidas;

        // Criação da lista unica para a Tabela
        List<MovimentacaoDTO> todasMovimentacoes = new ArrayList<>();

        entradas.forEach(e -> todasMovimentacoes
                .add(new MovimentacaoDTO(e.getDataEntrada(), e.getDescricaoEntrada(), "Entrada", e.getValorEntrada())));
        produtos.forEach(p -> todasMovimentacoes.add(new MovimentacaoDTO(p.getDataProduto(), p.getDescricaoProduto(),
                "Saída (Produto)", p.getValorProduto())));
        manutencoes.forEach(m -> todasMovimentacoes.add(new MovimentacaoDTO(m.getDataManutencao(),
                m.getNomeManutencao(), "Saída (Manutenção)", m.getValorManutencao())));
        funcionarios.forEach(f -> todasMovimentacoes.add(new MovimentacaoDTO(f.getDataAdmissaoFuncionario(),
                "Salário: " + f.getNomeFuncionario(), "Saída (Func)", f.getSalarioFuncionario())));

        // Ordenar por data decrescente
        todasMovimentacoes.sort((a, b) -> b.getData().compareTo(a.getData()));

        // Enviar para o HTML
        model.addAttribute("totalEntradas", totalEntradas);
        model.addAttribute("totalSaidas", totalSaidas);
        model.addAttribute("saldo", saldo);
        model.addAttribute("movimentacoes", todasMovimentacoes);
        model.addAttribute("mesAtual", mesBusca);
        model.addAttribute("anoAtual", anoBusca);

        return "balanco";
    }

}