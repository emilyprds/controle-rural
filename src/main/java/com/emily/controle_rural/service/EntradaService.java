package com.emily.controle_rural.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.emily.controle_rural.model.Entradas;
import com.emily.controle_rural.repository.EntradaRepository;

@Service
public class EntradaService {

    @Autowired
    private EntradaRepository entradaRepository;

 public void salvarEntradaComLogica(Entradas entrada) {

    String descricaoPura = entrada.getDescricaoEntrada();

    descricaoPura = descricaoPura.split(" \\(")[0]; 

//   Logica MENSAL
    if (entrada.isRepeteMensalmente()) {
        for (int i = 0; i < 12; i++) {
            Entradas mensal = new Entradas();
            mensal.setValorEntrada(entrada.getValorEntrada());
            mensal.setDataEntrada(entrada.getDataEntrada().plusMonths(i));
        //   Monta o nome do zero usando a descrição 
            mensal.setDescricaoEntrada(descricaoPura + " (Mensal " + (i + 1) + "/12)");
            entradaRepository.save(mensal);
        }
    } 
    //SEMANAL 
    else if (entrada.getQtdRepeticoes() > 1) {
        for (int i = 0; i < entrada.getQtdRepeticoes(); i++) {
            Entradas semanal = new Entradas();
            semanal.setValorEntrada(entrada.getValorEntrada());
            semanal.setDataEntrada(entrada.getDataEntrada().plusDays(i * 7));
            semanal.setDescricaoEntrada(descricaoPura + " (Semanal " + (i + 1) + "/" + entrada.getQtdRepeticoes() + ")");
            entradaRepository.save(semanal);
        }
    } 

    else {
        entrada.setDescricaoEntrada(descricaoPura);
        entradaRepository.save(entrada);
    }
}
}
