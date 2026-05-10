package com.emily.controle_rural.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.emily.controle_rural.model.Produtos;
import com.emily.controle_rural.repository.ProdutoRepository;
import com.emily.controle_rural.service.ProdutoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @Autowired
    private ProdutoService produtoService;

    @GetMapping("/cadProduto")
    public String abrirPagina(Model model) {

        model.addAttribute("produto", new Produtos());
        model.addAttribute("listaProdutos", repository.findAll());
        return "cadProduto";
    }

    @PostMapping("/saveProduto")
    public String saveProduto(@Valid Produtos produto,
            BindingResult result, RedirectAttributes attributes) throws IOException {

        if (result.hasErrors()) {
            return "cadProduto";
        }

        try {
            produtoService.salvarProdutoComLogica(produto);
            attributes.addFlashAttribute("mensagemSucessoProd", "Produto salvo com sucesso!");
        } catch (Exception e) {
            // Se o banco der erro, o sistema não "crasha" (não dá erro 500)
            attributes.addFlashAttribute("mensagemErroProd", "Erro técnico ao salvar no banco. Tente novamente.");
        }

        return "redirect:/cadProduto"; // Redireciona de volta para o formulário limpo
    }

    @GetMapping("/produtos/editar/{idProduto}")
    public String abrirEdicao(@PathVariable("idProduto") Long idProduto, Model model) {
        // Busca o produto pelo ID no banco
        Produtos produto = repository.findById(idProduto).orElse(null);

        if (produto == null) {
            return "redirect:/principal";
        }

        model.addAttribute("produto", produto);
        return "cadProduto";
    }

    @PostMapping("/produtos/editar/{idProduto}")
    public String atualizarProduto(@PathVariable("idProduto") Long id, @ModelAttribute("produto") Produtos produto,
            RedirectAttributes attributes) {
        produto.setIdProduto(id);

        try {
            repository.save(produto);
            attributes.addFlashAttribute("mensagemSucessoProd", "Produto alterado com sucesso!");
        } catch (Exception e) {

            attributes.addFlashAttribute("mensagemErroProd", "Erro técnico ao salvar no banco. Tente novamente.");
        }
        return "redirect:/cadProduto";
    }

    @GetMapping("/produtos/excluir/{idProduto}")
    public String excluirProduto(@PathVariable("idProduto") Long id) {

        repository.deleteById(id);

        return "redirect:/principal";
    }
}
