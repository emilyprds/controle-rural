package com.emily.controle_rural.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.emily.controle_rural.model.Entradas;
import com.emily.controle_rural.repository.EntradaRepository;
import com.emily.controle_rural.service.EntradaService;

@Controller
public class EntradaController {
    @Autowired
    private EntradaRepository repository;

    @Autowired
    private EntradaService entradaService;

    @GetMapping("/entrada")
    public String abrirEntrada(Model model) {

        model.addAttribute("entrada", new Entradas());

        model.addAttribute("listaEntrada", repository.findAll());

        return "entrada";
    }

    @PostMapping("/salvarEntrada")
    public String salvarEntrada(Entradas entrada, RedirectAttributes attributes) {

        try {
            entradaService.salvarEntradaComLogica(entrada);
            attributes.addFlashAttribute("mensagemSucessoEntr", "Venda salva com sucesso!");
        } catch (Exception e) {

            attributes.addFlashAttribute("mensagemErroEntr", "Erro técnico ao salvar no banco. Tente novamente.");
        }

        return "redirect:/entrada";
    }

    @GetMapping("/entradas/editar/{idEntrada}")
    public String abrirEdicao(@PathVariable("idEntrada") Long idEntrada, Model model) {

        Entradas entrada = repository.findById(idEntrada).orElse(null);

        if (entrada == null) {
            return "redirect:/principal";
        }

        model.addAttribute("entrada", entrada);
        return "entrada";
    }

    @PostMapping("/entradas/editar/{idEntrada}")
    public String atualizarEntrada(@PathVariable("idEntrada") Long id, @ModelAttribute("entrada") Entradas entrada,
            RedirectAttributes attributes) {

        entrada.setIdEntrada(id);
        try {
            repository.save(entrada);
            attributes.addFlashAttribute("mensagemSucessoEntr", "Venda alterada com sucesso!");
        } catch (Exception e) {

            attributes.addFlashAttribute("mensagemErroEntr", "Erro técnico ao salvar no banco. Tente novamente.");
        }

        return "redirect:/entrada";
    }

    @GetMapping("/entradas/excluir/{idEntrada}")
    public String excluirEntrada(@PathVariable("idEntrada") Long id) {

        repository.deleteById(id);

        return "redirect:/principal";
    }

}
