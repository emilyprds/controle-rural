package com.emily.controle_rural.dto;

import java.time.LocalDate;

public class MovimentacaoDTO {
    private LocalDate data;
    private String descricao;
    private String tipo;
    private Double valor;

    public MovimentacaoDTO(LocalDate data, String descricao, String tipo, Double valor) {
        this.data = data;
        this.descricao = descricao;
        this.tipo = tipo;
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
    

