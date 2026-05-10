package com.emily.controle_rural.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.emily.controle_rural.model.Manutencoes;
import com.emily.controle_rural.repository.ManutencoesRepository;
import com.emily.controle_rural.service.ManutencaoService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ManutencaoController {

    @Autowired
    private ManutencoesRepository repository;

    @Autowired
    private ManutencaoService manutencaoService;

    @GetMapping("/cadManutencao")
    public String abrirManutencao(Model model) {

        model.addAttribute("manutencao", new Manutencoes());
        model.addAttribute("listaManutencao", repository.findAll());

        return "cadManutencao";
    }

    @PostMapping("/salvarManutencao")
    public String salvarManutencao(Manutencoes manutencoes, RedirectAttributes attributes) {

        try {
            manutencaoService.salvarManutencaoComLogica(manutencoes);
            attributes.addFlashAttribute("mensagemSucessoMan", "Manutencão salvo com sucesso!");
        } catch (Exception e) {

            attributes.addFlashAttribute("mensagemErroMan", "Erro técnico ao salvar no banco. Tente novamente.");
        }

        return "redirect:/cadManutencao";
    }

    @GetMapping("/manutencao/editar/{idManutencao}")
    public String abrirEdicao(@PathVariable("idManutencao") Long id, Model model) {

        Manutencoes manutencao = repository.findById(id).orElse(null);

        if (manutencao == null) {
            return "redirect:/principal";
        }

        model.addAttribute("manutencao", manutencao);
        return "cadManutencao";
    }

    @PostMapping("/manutencao/editar/{idManutencao}")
    public String atualizarManutencao(@PathVariable("idManutencao") Long id,
            @ModelAttribute("manutencao") Manutencoes manutencao, RedirectAttributes attributes) {

        manutencao.setIdManutencao(id);

        try {
            repository.save(manutencao);
            attributes.addFlashAttribute("mensagemSucessoMan", "Manutencão alterada com sucesso!");
        } catch (Exception e) {

            attributes.addFlashAttribute("mensagemErroMan", "Erro técnico ao salvar no banco. Tente novamente.");
        }
        return "redirect:/cadManutencao";
    }

    @GetMapping("/manutencao/excluir/{idManutencao}")
    public String excluirManutencao(@PathVariable("idManutencao") Long id) {

        repository.deleteById(id);

        return "redirect:/principal";
    }

}
