package Pratica;

import java.time.LocalDate;

public class Pessoa {
	private String nome;
	private LocalDate data_nascimento;
	
	
	public Pessoa (String nome, LocalDate data_nascimento) {
		this.nome= nome;
		this.data_nascimento= data_nascimento;
	}

	public String getNome() {
		return nome;
	}
	
	public LocalDate getData_nasciemnto() {
		return data_nascimento;
		
	}
	
}
