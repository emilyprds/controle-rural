package com.emily.controle_rural.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.emily.controle_rural.model.Funcionarios;
import com.emily.controle_rural.repository.FuncionarioRepository;
import com.emily.controle_rural.service.FuncionarioService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FuncionarioController {

    @Autowired
    private FuncionarioRepository repository;

    @Autowired
    private FuncionarioService funcionarioService;

    @GetMapping("/cadFuncionario")
    public String abrirFuncionario(Model model) {

        model.addAttribute("funcionario", new Funcionarios());

        model.addAttribute("listaFuncionario", repository.findAll());
        return "cadFuncionario";
    }

    @PostMapping("/salvarFuncionario")
    public String salvarFuncionario(Funcionarios funcionario, RedirectAttributes attributes) {

        if (funcionario.getIdFuncionario() == null) {

            if (funcionario.getNomeFuncionario() == null || funcionario.getNomeFuncionario().trim().isEmpty()) {
                attributes.addFlashAttribute("mensagemErro", "O nome do funcionário é obrigatório!");
                return "redirect:/cadFuncionario";
            }

            try {
                funcionario.setDataAtual(funcionario.getDataAdmissaoFuncionario());
                repository.save(funcionario);
                attributes.addFlashAttribute("mensagemSucessoFun", "Funcionário salvo com sucesso!");
            } catch (Exception e) {

                attributes.addFlashAttribute("mensagemErroFun", "Erro técnico ao salvar no banco. Tente novamente.");
            }
        } else {
            List<Funcionarios> todos = repository.findAll();

            try {

                if (!funcionario.isFuncionarioAtivo()) {

                    for (Funcionarios valDemi : todos) {

                        if (valDemi.getCpfFuncionario() != null
                                && funcionario.getCpfFuncionario() != null
                                && valDemi.getCpfFuncionario()
                                        .equals(funcionario.getCpfFuncionario())) {

                            valDemi.setFuncionarioAtivo(false);

                            if (!valDemi.getNomeFuncionario()
                                    .contains("(Desligado)")) {

                                valDemi.setNomeFuncionario(
                                        valDemi.getNomeFuncionario()
                                                + " (Desligado)");
                            }

                            repository.save(valDemi);

                            System.out.println("Desligado: "
                                    + valDemi.getNomeFuncionario());
                        }
                    }

                }

                else {

                    repository.save(funcionario);
                }

                attributes.addFlashAttribute(
                        "mensagemSucessoFun",
                        "Funcionário alterado com sucesso!");

            } catch (Exception e) {

                attributes.addFlashAttribute(
                        "mensagemErroFun",
                        "Erro técnico ao salvar no banco. Tente novamente.");
            }
        }

        funcionarioService.addFuncionariosAutomatico();

        return "redirect:/cadFuncionario";
    }

    @GetMapping("/funcionarios/editar/{idFuncionario}")
    public String abrirEdicao(@PathVariable("idFuncionario") Long id, Model model) {

        Funcionarios funcionario = repository.findById(id).orElse(null);

        if (funcionario == null) {
            return "redirect:/principal";
        }

        model.addAttribute("funcionario", funcionario);
        return "cadFuncionario";
    }

    @GetMapping("/funcionarios/excluir/{idFuncionario}")
    public String excluirFuncionario(@PathVariable("idFuncionario") Long id) {

        repository.deleteById(id);

        return "redirect:/principal";
    }

}
