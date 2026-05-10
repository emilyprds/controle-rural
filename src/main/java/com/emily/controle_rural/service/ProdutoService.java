package com.emily.controle_rural.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.emily.controle_rural.model.Produtos;
import com.emily.controle_rural.repository.ProdutoRepository;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public void salvarProdutoComLogica(Produtos produto) {


        String descricaoPura = produto.getDescricaoProduto();

        descricaoPura = descricaoPura.split(" \\(")[0];


        if (produto.isRepeticoesMensal()) {

            for (int i = 0; i < 12; i++) {

                Produtos mensal = new Produtos();

                mensal.setDescricaoProduto(
                        descricaoPura
                                + " (Mensal "
                                + (i + 1)
                                + "/12)");

                mensal.setCategoriaProduto(
                        produto.getCategoriaProduto());

                mensal.setValorProduto(
                        produto.getValorProduto());

                mensal.setDataProduto(
                        produto.getDataProduto().plusMonths(i));

                mensal.setRepeticoesMensal(true);

                mensal.setRepeticoesProduto(0);

                produtoRepository.save(mensal);
            }
        }


        // LÓGICA SEMANAL
        else if (produto.getRepeticoesProduto() > 1) {

            for (int i = 0; i < produto.getRepeticoesProduto(); i++) {

                Produtos semanal = new Produtos();

                semanal.setDescricaoProduto(
                        descricaoPura
                                + " (Semanal "
                                + (i + 1)
                                + "/"
                                + produto.getRepeticoesProduto()
                                + ")");

                semanal.setCategoriaProduto(
                        produto.getCategoriaProduto());

                semanal.setValorProduto(
                        produto.getValorProduto());

                semanal.setDataProduto(
                        produto.getDataProduto().plusDays(i * 7));

                semanal.setRepeticoesMensal(false);

                semanal.setRepeticoesProduto(
                        produto.getRepeticoesProduto());

                produtoRepository.save(semanal);
            }
        }

        else {

            produto.setDescricaoProduto(descricaoPura);

            produtoRepository.save(produto);
        }
    }
}