package com.emily.controle_rural.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


@Entity
public class Entradas {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEntrada;

    @NotBlank(message = "A descrição é obrigatória")
    private String descricaoEntrada;

    @NotNull(message = "O valor é obrigatório")
    @Positive(message = "O valor deve ser maior que zero")
    private Double valorEntrada;
	
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataEntrada;

	@NotNull(message = "O campo é obrigatório")
    private int qtdRepeticoes;

    @NotNull(message = "O campo é obrigatório")
    private boolean repeteMensalmente;

    public Long getIdEntrada() {
        return idEntrada;
    }

    public void setIdEntrada(Long idEntrada) {
        this.idEntrada = idEntrada;
    }

    public String getDescricaoEntrada() {
        return descricaoEntrada;
    }

    public void setDescricaoEntrada(String descricaoEntrada) {
        this.descricaoEntrada = descricaoEntrada;
    }

    public Double getValorEntrada() {
        return valorEntrada;
    }

    public void setValorEntrada(Double valorEntrada) {
        this.valorEntrada = valorEntrada;
    }

    public int getQtdRepeticoes() {
        return qtdRepeticoes;
    }

    public void setQtdRepeticoes(int qtdRepeticoes) {
        this.qtdRepeticoes = qtdRepeticoes;
    }

    public boolean isRepeteMensalmente() {
        return repeteMensalmente;
    }

    public void setRepeteMensalmente(boolean repeteMensalmente) {
        this.repeteMensalmente = repeteMensalmente;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    

}