package com.emily.controle_rural.service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.emily.controle_rural.model.Funcionarios;
import com.emily.controle_rural.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    public void addFuncionariosAutomatico() {

        List<Funcionarios> todos = funcionarioRepository.findAll();

        YearMonth mesAtual = YearMonth.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");

        for (Funcionarios funcionario : todos) {


            // IGNORA REGISTROS MENSAIS
            if (funcionario.getNomeFuncionario() != null
                    && funcionario.getNomeFuncionario().contains(" - ")) {
                continue;
            }


            // FUNCIONÁRIO DESLIGADO
            if (!funcionario.isFuncionarioAtivo()) {

                // adiciona Desligadoapenas no original
                if (!funcionario.getNomeFuncionario().contains("(Desligado)")) {

                    funcionario.setNomeFuncionario(
                            funcionario.getNomeFuncionario() + " (Desligado)");

                    funcionarioRepository.save(funcionario);

                    System.out.println("Funcionário desligado: "
                            + funcionario.getNomeFuncionario());
                }


                continue;
            }


            LocalDate dataBase = funcionario.getDataAtual() != null
                    ? funcionario.getDataAtual()
                    : funcionario.getDataAdmissaoFuncionario();

            if (dataBase == null) {
                continue;
            }

            YearMonth competencia = YearMonth.from(dataBase);


            // GERA MESES FALTANTES
            while (competencia.isBefore(mesAtual)) {

                competencia = competencia.plusMonths(1);

                final YearMonth competenciaFinal = competencia;

                // verifica se ja existe registro desse cpf nesse mês
                boolean jaExiste = todos.stream().anyMatch(f ->

                        f.getCpfFuncionario() != null
                                && funcionario.getCpfFuncionario() != null

                                && f.getCpfFuncionario()
                                        .equals(funcionario.getCpfFuncionario())

                                && f.getDataAtual() != null

                                && YearMonth.from(f.getDataAtual())
                                        .equals(competenciaFinal));

                if (jaExiste) {
                    continue;
                }


                // CRIA NOVO REGISTROo
                Funcionarios novoRegistro = new Funcionarios();

                novoRegistro.setNomeFuncionario(
                        funcionario.getNomeFuncionario()
                                + " - "
                                + competencia.format(formatter));

                novoRegistro.setSalarioFuncionario(
                        funcionario.getSalarioFuncionario());

                novoRegistro.setCargoFuncionario(
                        funcionario.getCargoFuncionario());

                novoRegistro.setTelefoneFuncionario(
                        funcionario.getTelefoneFuncionario());

                novoRegistro.setCpfFuncionario(
                        funcionario.getCpfFuncionario());

                novoRegistro.setFuncionarioAtivo(true);

                novoRegistro.setDataAdmissaoFuncionario(
                        funcionario.getDataAdmissaoFuncionario());

                novoRegistro.setDataAtual(
                        competencia.atDay(1));

                funcionarioRepository.save(novoRegistro);

                System.out.println("Registro criado: "
                        + novoRegistro.getNomeFuncionario());
            }
        }
    }
}