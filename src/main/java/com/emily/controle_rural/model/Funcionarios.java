package com.emily.controle_rural.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;


@Entity
public class Funcionarios {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFuncionario;

    @NotBlank(message = "O nome é obrigatório")
    private String nomeFuncionario;

    @NotBlank(message = "O CPF é obrigatório")
    private String cpfFuncionario;

   	@NotNull(message = "O campo é obrigatório")
    private double salarioFuncionario;
	
    @NotNull(message = "O campo é obrigatório")
    private String cargoFuncionario;
	
     @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataAdmissaoFuncionario;

     @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataAtual;
	
    private String telefoneFuncionario;

    private boolean funcionarioAtivo;

    public Long getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(Long idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public void setNomeFuncionario(String nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }

    public double getSalarioFuncionario() {
        return salarioFuncionario;
    }

    public void setSalarioFuncionario(double salarioFuncionario) {
        this.salarioFuncionario = salarioFuncionario;
    }

    public String getCargoFuncionario() {
        return cargoFuncionario;
    }

    public void setCargoFuncionario(String cargoFuncionario) {
        this.cargoFuncionario = cargoFuncionario;
    }

    public LocalDate getDataAdmissaoFuncionario() {
        return dataAdmissaoFuncionario;
    }

    public void setDataAdmissaoFuncionario(LocalDate dataAdmissaoFuncionario) {
        this.dataAdmissaoFuncionario = dataAdmissaoFuncionario;
    }

    public String getTelefoneFuncionario() {
        return telefoneFuncionario;
    }

    public void setTelefoneFuncionario(String telefoneFuncionario) {
        this.telefoneFuncionario = telefoneFuncionario;
    }

    public boolean isFuncionarioAtivo() {
        return funcionarioAtivo;
    }

    public void setFuncionarioAtivo(boolean funcionarioAtivo) {
        this.funcionarioAtivo = funcionarioAtivo;
    }

    public String getCpfFuncionario() {
        return cpfFuncionario;
    }

    public void setCpfFuncionario(String cpfFuncionario) {
        this.cpfFuncionario = cpfFuncionario;
    }

    public LocalDate getDataAtual() {
        return dataAtual;
    }

    public void setDataAtual(LocalDate dataAtual) {
        this.dataAtual = dataAtual;
    }


	
    
    

}