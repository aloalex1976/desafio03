package com.treinamento.desafio03.dto;

import java.time.LocalDate;

import org.hibernate.validator.constraints.br.CPF;

import com.treinamento.desafio03.entities.Client;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class ClientDTO {
	
	private Long id;
	
	@NotBlank(message = "Nome não pode ser vazio. Campo requerido")
	private String name;
	
	private String cpf;
	
	private Double income;
	
	@PastOrPresent(message = "A data não pode ser futura")
	private LocalDate birthDate;
	
	private Integer children;
	
	public ClientDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
		super();
		this.id        = id;
		this.name      = name;
		this.cpf       = cpf;
		this.income    = income;
		this.birthDate = birthDate;
		this.children  = children;
	}
	
	public ClientDTO(Client entity) {
		
		id        = entity.getId();
		name      = entity.getName();
		cpf       = entity.getCpf();
		income    = entity.getIncome();
		birthDate = entity.getBirthDate();
		children  = entity.getChildren();
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getCpf() {
		return cpf;
	}

	public Double getIncome() {
		return income;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public Integer getChildren() {
		return children;
	}
	
	
	

}
