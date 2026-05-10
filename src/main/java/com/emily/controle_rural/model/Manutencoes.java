package com.emily.controle_rural.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;


@Entity
@Table(name = "MANUTENCOES")
public class Manutencoes {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idManutencao;

    @NotBlank(message = "O nome é obrigatório")
    private String nomeManutencao;

	@NotBlank(message = "A descrição é obrigatório")
    private String descricaoManutencao;
	
	@NotNull(message = "O valor é obrigatório")
    @Positive(message = "O valor deve ser maior que zero")
    private Double valorManutencao;
	
	@NotNull(message = "O campo é obrigatório")
	private LocalDate dataManutencao;
	
	@NotNull(message = "O campo é obrigatório")
	private String statusManutencao;
	
	@NotNull(message = "O campo é obrigatório")
	private boolean periodicaManutencao;

	private Integer mesesPeriodicaManutencao;

	public Long getIdManutencao() {
		return idManutencao;
	}

	public void setIdManutencao(Long idManutencao) {
		this.idManutencao = idManutencao;
	}

	public String getNomeManutencao() {
		return nomeManutencao;
	}

	public void setNomeManutencao(String nomeManutencao) {
		this.nomeManutencao = nomeManutencao;
	}

	public String getDescricaoManutencao() {
		return descricaoManutencao;
	}

	public void setDescricaoManutencao(String descricaoManutencao) {
		this.descricaoManutencao = descricaoManutencao;
	}

	public Double getValorManutencao() {
		return valorManutencao;
	}

	public void setValorManutencao(Double valorManutencao) {
		this.valorManutencao = valorManutencao;
	}

	public LocalDate getDataManutencao() {
		return dataManutencao;
	}

	public void setDataManutencao(LocalDate dataManutencao) {
		this.dataManutencao = dataManutencao;
	}

	public String getStatusManutencao() {
		return statusManutencao;
	}

	public void setStatusManutencao(String statusManutencao) {
		this.statusManutencao = statusManutencao;
	}

	public boolean isPeriodicaManutencao() {
		return periodicaManutencao;
	}

	public void setPeriodicaManutencao(boolean periodicaManutencao) {
		this.periodicaManutencao = periodicaManutencao;
	}

	public Integer getMesesPeriodicaManutencao() {
		return mesesPeriodicaManutencao;
	}

	public void setMesesPeriodicaManutencao(Integer mesesPeriodicaManutencao) {
		this.mesesPeriodicaManutencao = mesesPeriodicaManutencao;
	}
	
}