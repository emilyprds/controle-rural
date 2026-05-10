package com.emily.controle_rural.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.emily.controle_rural.model.Entradas;
import com.emily.controle_rural.model.Funcionarios;
import com.emily.controle_rural.model.Manutencoes;
import com.emily.controle_rural.model.Produtos;
import com.emily.controle_rural.repository.EntradaRepository;
import com.emily.controle_rural.repository.FuncionarioRepository;
import com.emily.controle_rural.repository.ManutencoesRepository;
import com.emily.controle_rural.repository.ProdutoRepository;


@Controller
public class PrincipalController {

        @Autowired
        private EntradaRepository entradaRepository;

        @Autowired
        private FuncionarioRepository funcionarioRepository;

        @Autowired
        private ProdutoRepository produtoRepository; 

        @Autowired
        private ManutencoesRepository manutencaoRepository; 


        @GetMapping("/principal")
        public String abrirPrincipal(Model model) {

      
                double valorEntradas = entradaRepository.findAll().stream()
                                .mapToDouble(e -> e.getValorEntrada()).sum();


                double totalSalarios = funcionarioRepository.findAll().stream()
                                .mapToDouble(f -> f.getSalarioFuncionario()).sum();

                double totalProdutos = produtoRepository.findAll().stream()
                                .mapToDouble(p -> p.getValorProduto()).sum();

                double totalManutencoes = manutencaoRepository.findAll().stream()
                                .mapToDouble(m -> m.getValorManutencao()).sum();

      
                double totalSaidas = totalSalarios + totalProdutos + totalManutencoes;
                double saldoReal = valorEntradas - totalSaidas;

                long pendentes = manutencaoRepository.countByStatusManutencao("Pendente");

                model.addAttribute("valorBruto", valorEntradas);
                model.addAttribute("saldoReal", saldoReal);
                model.addAttribute("manutencoesPendentes", pendentes);

                model.addAttribute("listaEntradas", entradaRepository.findAll());
                model.addAttribute("listaProdutos", produtoRepository.findAll());
                model.addAttribute("listaFuncionarios", funcionarioRepository.findAll());
                model.addAttribute("listaManutencoes", manutencaoRepository.findAll());

               

                return "principal";
        }

        @GetMapping("/pesquisaEnt")
        public String pesquisarEntrada(
                        @RequestParam(value = "descricaoEntrada", required = false) String desc,
                        @RequestParam(value = "mes", required = false) Integer mes,
                        @RequestParam(value = "ano", required = false) Integer ano,
                        Model model) {

                abrirPrincipal(model);

                List<Entradas> resultado;

                if (mes != null && ano != null && mes != 0) {
                        resultado = entradaRepository.buscarPorMesEAno(desc, mes, ano);
                } else if (desc != null && !desc.isEmpty()) {
                        resultado = entradaRepository.findByDescricaoEntradaContainingIgnoreCase(desc);
                } else {
                        resultado = entradaRepository.findAll();
                }

                model.addAttribute("listaEntradas", resultado);
                model.addAttribute("mesVend", mes);
                model.addAttribute("anoVend", ano);

                return "principal";
        }

        @GetMapping("/pesquisaProd")
        public String pesquisarProdutos(

                        @RequestParam(value = "descricaoProduto", required = false) String desc,
                        @RequestParam(value = "mes", required = false) Integer mes,
                        @RequestParam(value = "ano", required = false) Integer ano,
                        Model model) {

                abrirPrincipal(model);

                List<Produtos> resultado;

                if (mes != null && ano != null && mes != 0) {
                        resultado = produtoRepository.buscarPorMesEAno(desc, mes, ano);
                } else if (desc != null && !desc.isEmpty()) {
                        resultado = produtoRepository.findByDescricaoProdutoContainingIgnoreCase(desc);
                } else {
                        resultado = produtoRepository.findAll();
                }

                model.addAttribute("listaProdutos", resultado);
                model.addAttribute("mesProd", mes);
                model.addAttribute("anoProd", ano);

                return "principal";
        }

        @GetMapping("/pesquisaFunc")
        public String pesquisarFuncionarios(
                        // MUDANÇA AQUI: de "nomeFun" para "nomeFuncionario"
                        @RequestParam(value = "nomeFuncionario", required = false) String nomeFun,
                        @RequestParam(value = "mes", required = false) Integer mes,
                        @RequestParam(value = "ano", required = false) Integer ano,
                        Model model) {

                abrirPrincipal(model);

                List<Funcionarios> resultado;

                if (mes != null && ano != null && mes != 0) {
                        resultado = funcionarioRepository.buscarPorMesEAno(nomeFun, mes, ano);
                } else if (nomeFun != null && !nomeFun.isEmpty()) {
                        resultado = funcionarioRepository.findByNomeFuncionarioContainingIgnoreCase(nomeFun);
                } else {
                        resultado = funcionarioRepository.findAll();
                }

                model.addAttribute("listaFuncionarios", resultado);
                model.addAttribute("mesFun", mes);
                model.addAttribute("anoFun", ano);


                
                return "principal";
        }

        @GetMapping("/pesquisaManu")
        public String pesquisarManutencao(
                        @RequestParam(value = "descricaoManutencao", required = false) String descMan,
                        @RequestParam(value = "mes", required = false) Integer mes,
                        @RequestParam(value = "ano", required = false) Integer ano,
                        Model model) {

      
                abrirPrincipal(model);

                List<Manutencoes> resultado;

                if (mes != null && ano != null && mes != 0) {
                        resultado = manutencaoRepository.buscarPorMesEAno(descMan, mes, ano);
                } else if (descMan != null && !descMan.isEmpty()) {
                        // Se só tiver o nome
                        resultado = manutencaoRepository.findByNomeManutencaoContainingIgnoreCase(descMan);
                } else {
                  
                        resultado = manutencaoRepository.findAll();
                }

                model.addAttribute("listaManutencoes", resultado);

                model.addAttribute("mesManu", mes);
                model.addAttribute("anoManu", ano);

                return "principal";
        }

}