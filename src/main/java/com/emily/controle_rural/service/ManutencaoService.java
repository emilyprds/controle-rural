package com.emily.controle_rural.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.emily.controle_rural.model.Manutencoes;
import com.emily.controle_rural.repository.ManutencoesRepository;


@Service
public class ManutencaoService {

    @Autowired
    private ManutencoesRepository manutencaoRepository;

    public void salvarManutencaoComLogica(Manutencoes manutencao) {

        String nomePuro = manutencao.getNomeManutencao()
                .split(" \\(")[0];

        String descricaoPura = manutencao.getDescricaoManutencao()
                .split(" \\(")[0];


        if (manutencao.isPeriodicaManutencao()
                && manutencao.getMesesPeriodicaManutencao() != null
                && manutencao.getMesesPeriodicaManutencao() > 0) {

            int intervalo = manutencao.getMesesPeriodicaManutencao();

            // máximo 1 ano
            int quantidadeGeracoes = 12 / intervalo;

            for (int i = 0; i < quantidadeGeracoes; i++) {

                Manutencoes nova = new Manutencoes();

                nova.setNomeManutencao(
                        nomePuro
                                + " ("
                                + (i * intervalo)
                                + " meses)");

                nova.setDescricaoManutencao(descricaoPura);

                nova.setValorManutencao(
                        manutencao.getValorManutencao());

                nova.setStatusManutencao(
                        manutencao.getStatusManutencao());

                nova.setPeriodicaManutencao(true);

                nova.setMesesPeriodicaManutencao(intervalo);

                nova.setDataManutencao(
                        manutencao.getDataManutencao()
                                .plusMonths((long) i * intervalo));

                manutencaoRepository.save(nova);
            }
        }

        else {

            manutencao.setNomeManutencao(nomePuro);
            manutencao.setDescricaoManutencao(descricaoPura);

            manutencaoRepository.save(manutencao);
        }
    }
}