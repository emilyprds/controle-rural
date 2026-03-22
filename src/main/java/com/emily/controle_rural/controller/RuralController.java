package com.emily.controle_rural.controller;

import com.emily.controle_rural.model.Despesa;
import com.emily.controle_rural.repository.DespesaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort; // IMPORT CORRETO AQUI
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class RuralController {

    @Autowired
    private DespesaRepository repository;

    @GetMapping("/")
    public String home(
            @RequestParam(name = "mes", required = false) Integer mes,
            @RequestParam(name = "ano", required = false) Integer ano,
            Model model) {
        
        List<Despesa> listaSalva;
        Sort sort = Sort.by(Sort.Direction.DESC, "data");

        if (mes != null && ano != null) {
            LocalDate inicio = LocalDate.of(ano, mes, 1);
            LocalDate fim = inicio.withDayOfMonth(inicio.lengthOfMonth());
            listaSalva = repository.findByDataBetween(inicio, fim, sort);
        } else {
            listaSalva = repository.findAll(sort);
        }

        double totalDespesas = listaSalva.stream().mapToDouble(Despesa::getValor).sum();
        double totalProducao = 5000.00;
        double lucro = totalProducao - totalDespesas;

        model.addAttribute("despesas", listaSalva);
        model.addAttribute("totalDespesas", totalDespesas);
        model.addAttribute("totalProducao", totalProducao);
        model.addAttribute("lucro", lucro);
        
        // Se não estiver editando, cria uma despesa vazia para o formulário
        if (!model.containsAttribute("despesa")) {
            model.addAttribute("despesa", new Despesa());
        }
        
        return "index";
    }

    @PostMapping("/despesas")
    public String salvar(@Valid Despesa despesa, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return home(null, null, model);
        }
        repository.save(despesa);
        return "redirect:/";
    }

    @GetMapping("/despesas/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/despesas/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Despesa despesa = repository.findById(id).orElse(new Despesa());
        model.addAttribute("despesa", despesa);
        return home(null, null, model); // Reutiliza a lógica da home para preencher a tabela
    }
}