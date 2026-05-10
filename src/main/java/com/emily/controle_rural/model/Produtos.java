package com.emily.controle_rural.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class Produtos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProduto;

    @NotBlank(message = "A descrição é obrigatória")
    private String descricaoProduto;

    @NotBlank(message = "A categoria é obrigatória")
    private String categoriaProduto;

    @NotNull(message = "O valor é obrigatório")
    @Positive(message = "O valor deve ser maior que zero")
    private Double valorProduto;

    private int repeticoesProduto;

    private boolean repeticoesMensal;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataProduto;

    public Long getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }

    public String getDescricaoProduto() {
        return descricaoProduto;
    }

    public void setDescricaoProduto(String descricaoProduto) {
        this.descricaoProduto = descricaoProduto;
    }

    public String getCategoriaProduto() {
        return categoriaProduto;
    }

    public void setCategoriaProduto(String categoriaProduto) {
        this.categoriaProduto = categoriaProduto;
    }

    public Double getValorProduto() {
        return valorProduto;
    }

    public void setValorProduto(Double valorProduto) {
        this.valorProduto = valorProduto;
    }

    public int getRepeticoesProduto() {
        return repeticoesProduto;
    }

    public void setRepeticoesProduto(int repeticoesProduto) {
        this.repeticoesProduto = repeticoesProduto;
    }

    public boolean isRepeticoesMensal() {
        return repeticoesMensal;
    }

    public void setRepeticoesMensal(boolean repeticoesMensal) {
        this.repeticoesMensal = repeticoesMensal;
    }

    public LocalDate getDataProduto() {
        return dataProduto;
    }

    public void setDataProduto(LocalDate dataProduto) {
        this.dataProduto = dataProduto;
    }

}